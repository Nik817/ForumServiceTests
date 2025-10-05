package cohort_65.java.forumservice.post.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class CommentTest {

    @Test
    void addLikeShouldIncreaseLikes() {
        Comment comment = new Comment("user", "message");
        comment.addLike();
        assertThat(comment.getLikes()).isEqualTo(1);
    }

    @Test
    void addLikeMultipleTimes() {
        Comment comment = new Comment("user", "message");
        comment.addLike();
        comment.addLike();
        comment.addLike();
        assertThat(comment.getLikes()).isEqualTo(3);
    }

    @Test
    void constructorShouldSetUserAndMessage() {
        Comment comment = new Comment("user", "message");
        assertThat(comment.getUser()).isEqualTo("user");
        assertThat(comment.getMessage()).isEqualTo("message");
        assertThat(comment.getLikes()).isEqualTo(0);
    }

    @Test
    void dateCreatedShouldBeInitialized() {
        Comment comment = new Comment("user", "message");
        assertThat(comment.getDateCreated()).isNotNull();
    }
}
