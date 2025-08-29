package com.jovnc.tdd;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Develop an HTTP client that fetch all posts from the post-service and return them as a list. The
 * post-service returns the all posts with pagination. The client should fetch all pages and return
 * the result as a list.
 */
@Component
public class PostClient {

  private final WebClient webClient;

  public PostClient(WebClient webClient) {
    this.webClient = webClient;
  }

  public List<Post> fetchAllPosts() {

    List<Post> allPosts = new ArrayList<>();
    int limit = 30;
    int skip = 0;
    long totalResult = 0;

    do {
      PostResult result =
          webClient
              .get()
              .uri("/posts?limit=%s&skip=%s".formatted(limit, skip))
              .accept(MediaType.APPLICATION_JSON)
              .retrieve()
              .bodyToMono(PostResult.class)
              .block();

      totalResult = result.total();
      skip += limit;
      allPosts.addAll(result.posts());
    } while (allPosts.size() < totalResult);

    return allPosts;
  }
}
