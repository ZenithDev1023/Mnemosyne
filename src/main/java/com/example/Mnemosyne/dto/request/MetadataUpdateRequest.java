package com.example.Mnemosyne.dto.request;

import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MetadataUpdateRequest {

    private String documentType;
    private String summary;
    private List<String> topics;
    private Map<String, Object> metadata;
    private String sentiment;
    
}
