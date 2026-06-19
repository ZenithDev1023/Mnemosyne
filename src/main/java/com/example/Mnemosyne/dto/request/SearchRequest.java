package com.example.Mnemosyne.dto.request;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchRequest {

    @NotBlank(message = "Query text is required")
    private String queryText;

    @Builder.Default
    @Min(value = 1, message = "minimum is 1")
    @Max(value = 10, message = "Limit is 10")
    private Integer limit = 10;

    @Builder.Default
    private String searchType = "HYBRID";

    private String documentType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private List<String> topics;
    private Map<String, Object> metadata;

    @Builder.Default
    private Boolean includeExplainability = false;

    @Builder.Default
    private Boolean useCache = true;
    
}
