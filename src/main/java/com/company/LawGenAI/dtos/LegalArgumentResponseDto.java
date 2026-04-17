package com.company.LawGenAI.dtos;


import lombok.Data;

import java.util.List;

@Data
public class LegalArgumentResponseDto {

    private List<String> arguments;
}
