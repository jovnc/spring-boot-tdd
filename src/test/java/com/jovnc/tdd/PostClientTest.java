package com.jovnc.tdd;

import java.util.List;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;
import org.wiremock.spring.InjectWireMock;

import static org.assertj.core.api.Assertions.assertThat;

@EnableWireMock({@ConfigureWireMock(name = "posts", filesUnderClasspath = "wiremock", port = 0)})
class PostClientTest {

  @InjectWireMock("posts")
  private WireMockServer wireMockServer;

  private PostClient cut;

  @BeforeEach
  void setUp() {
    this.cut = new PostClient(WebClient.builder().baseUrl(wireMockServer.baseUrl()).build());
  }

  @Test
  public void shouldReturnAllPosts() throws Exception {
    List<Post> result = cut.fetchAllPosts();
    assertThat(result).hasSize(90);
  }
}
