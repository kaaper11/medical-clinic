package com.kaaper11.medicalclinic.dto;

import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class PageDto<T> {
    final List<T> content;
    final Integer page;
    final Integer size;
    final Integer total;
    final Integer totalPages;
}
