package com.jovnc.tdd;

import jakarta.validation.constraints.NotBlank;

public record CommentCreationRequest(@NotBlank String content) {}
