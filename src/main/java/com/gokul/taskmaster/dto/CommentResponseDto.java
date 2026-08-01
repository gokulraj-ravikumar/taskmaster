    package com.gokul.taskmaster.dto;

    import lombok.Getter;
    import lombok.Setter;

    import java.time.LocalDateTime;

    @Getter
    @Setter
    public class CommentResponseDto {
        private Long id;
        private String content;
        private String attachmentUrl;
        private String authorName;
        private LocalDateTime createdAt;
    }
