package com.jovnc.tdd;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.extension.MediaType.APPLICATION_JSON;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpHeaders.ACCEPT;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Import(WebSecurityConfiguration.class)
@WebMvcTest(CommentApiController.class)
class CommentApiControllerTest {
  @Autowired private MockMvc mockMvc;

  @MockitoBean private CommentService commentService;

  @Test
  void shouldAllowAnonymousUsersToGetAllComments() throws Exception {

    when(commentService.findAll())
        .thenReturn(
            List.of(
                new Comment(UUID.randomUUID(), "40", "Lorem Ipsum", LocalDate.now()),
                new Comment(UUID.randomUUID(), "41", "Nice post", LocalDate.now()),
                new Comment(UUID.randomUUID(), "42", "Thanks for sharing", LocalDate.now())));

    this.mockMvc
        .perform(get("/api/comments").header(ACCEPT, APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(jsonPath("$.length()").value(3))
        .andExpect(jsonPath("$[0].content", notNullValue()))
        .andExpect(jsonPath("$[0].authorId", notNullValue()))
        .andExpect(jsonPath("$[0].id", notNullValue()))
        .andExpect(jsonPath("$[0].creationDate", notNullValue()));
  }

  @Test
  void shouldRejectAnonymousUsersWhenCreeatingComments() throws Exception {
    this.mockMvc
        .perform(
            post("/api/comments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
          {
          "content": "This is a new comment"
          }
          """))
        .andExpect(status().isUnauthorized());
  }

  @Test
  @WithMockUser(
      username = "user",
      roles = {"USER"})
  void shouldRejectAuthenticatedUserWithoutAdminRoleWhenCreatingComments() throws Exception {
    this.mockMvc
        .perform(
            post("/api/comments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
          {
          "content": "This is a new comment"
          }
          """))
        .andExpect(status().isForbidden());
  }

  @Test
  @WithMockUser(
      username = "admin",
      roles = {"USER", "ADMIN"})
  void shouldFailOnInvalidCommentData() throws Exception {
    this.mockMvc
        .perform(
            post("/api/comments")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
          {
            "content": ""
          }
          """))
        .andExpect(status().isBadRequest());
  }

  @Test
  @WithMockUser(
      username = "admin",
      roles = {"USER", "ADMIN"})
  void shouldCreateCommentWhenUserIsAuthenticatedAndAdmin() throws Exception {
    this.mockMvc
        .perform(
            post("/api/comments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
          {
            "content": "This is a new comment"
          }
          """))
        .andExpect(status().isOk()); // TODO: complete implementation
  }
}
