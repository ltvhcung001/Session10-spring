package org.example.session10.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Meta {
    private long totalRecords;
    private int currentPage;
    private int totalPages;
    private int pageSize;
}
