package com.jovnc.tdd;

import java.util.Set;

public record Post(
    long id, String title, String body, long authorId, Set<String> tags, long reaction) {}
