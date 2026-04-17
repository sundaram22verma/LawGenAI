package com.company.LawGenAI.service;


import com.company.LawGenAI.dtos.DocumentInfoDto;
import com.company.LawGenAI.dtos.DocumentUploadResponseDto;
import com.company.LawGenAI.entities.Document;
import com.company.LawGenAI.entities.LegalCase;
import com.company.LawGenAI.repository.DocumentRepository;
import com.company.LawGenAI.repository.LegalCaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


@Service
@RequiredArgsConstructor
public class DocumentService {

    @Value("${document.upload.directory}")
    private String uploadDir;
    private final DocumentRepository documentRepository;
    private final LegalCaseRepository legalCaseRepository;

    public DocumentUploadResponseDto saveFile(MultipartFile file, Long caseId) throws IOException {

        if (file.isEmpty()) {
            throw new IOException("File is empty");
        }

        // Ensure upload directory is absolute path
        Path uploadPath = Paths.get(uploadDir).toAbsolutePath();
        File dir = uploadPath.toFile();
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String fileName = file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        File destFile = filePath.toFile();
        file.transferTo(destFile);

        Document document = new Document();
        document.setFileName(fileName);
        document.setFilePath(filePath.toString());
        document.setFileSize(file.getSize());

        // 🔗 Link to LegalCase if caseId is present
        if (caseId != null) {
            LegalCase legalCase = legalCaseRepository.findById(caseId)
                    .orElseThrow(() -> new RuntimeException("Case not found"));
            document.setLegalCase(legalCase);
        }


        documentRepository.save(document);

        return new DocumentUploadResponseDto(
                document.getFileName(),
                document.getFilePath(),
                document.getFileSize()
        );
    }



    public List<DocumentInfoDto> getAllDocuments() {
        return documentRepository.findAll().stream().map(doc ->
                new DocumentInfoDto(
                        doc.getId(),
                        doc.getFileName(),
                        doc.getFilePath(),
                        doc.getFileSize(),
                        doc.getUploadedAt() != null ? doc.getUploadedAt().toString() : "N/A"
                )
        ).toList();
    }


    public File getDocumentFile(Long id) throws IOException {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new FileNotFoundException("Document not found"));
        return new File(doc.getFilePath());
    }

    public void deleteDocument(Long id){
        Document document = documentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Document not found with ID: "+ id));

        // delete file from storage
        File file = new File(document.getFilePath());
        if(file.exists()){
            file.delete();
        }
        // delete record from db
        documentRepository.deleteById(id);
    }

}
