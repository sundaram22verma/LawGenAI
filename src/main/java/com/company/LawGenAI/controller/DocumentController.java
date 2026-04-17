package com.company.LawGenAI.controller;

import com.company.LawGenAI.advices.ApiResponse;
import com.company.LawGenAI.dtos.DocumentInfoDto;
import com.company.LawGenAI.dtos.DocumentUploadResponseDto;
import com.company.LawGenAI.service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @PostMapping("/upload")
    public ResponseEntity<DocumentUploadResponseDto> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "caseId", required = false) Long caseId
    ) throws IOException {
        DocumentUploadResponseDto response = documentService.saveFile(file, caseId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<DocumentInfoDto>> getAllDocuments() {
        return ResponseEntity.ok(documentService.getAllDocuments());
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadDocument(@PathVariable Long id) throws IOException {
        // 1. Database se file info fetch karein aur actual File object lein
        File file = documentService.getDocumentFile(id);

        if (!file.exists()) {
            throw new FileNotFoundException("File not found on disk at: " + file.getAbsolutePath());
        }

        // 2. File path ko Resource mein convert karein
        Path path = file.toPath();
        Resource resource = new UrlResource(path.toUri());

        // 3. Headers set karein (Isse browser ko pata chalta hai ki ye download file hai)
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
                .header(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION)
                .contentLength(file.length())
                .body(resource);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteDocument(@PathVariable Long id) {
        documentService.deleteDocument(id);
        return ResponseEntity.ok(new ApiResponse<>("Document deleted successfully."));
    }
}