package com.example.lms.dto.book;

import java.util.List;

public interface BookUpsertDTO {
    String getName();
    List<Integer> getAuthorIds();
    List<Integer> getCategoryIds();
    List<Integer> getPublisherIds();
}
