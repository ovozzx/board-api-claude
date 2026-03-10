package com.board.api.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Category {

    private Long categoryId;
    private String categoryName;
    private Boolean isUsable;
}
