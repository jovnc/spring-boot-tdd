package com.jovnc.tdd;

import java.util.List;

public record PostResult(long total, long skip, long limit, List<Post> posts) {}
