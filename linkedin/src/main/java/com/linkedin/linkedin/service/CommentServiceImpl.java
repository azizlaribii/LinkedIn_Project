package com.linkedin.linkedin.service;

import com.linkedin.linkedin.entity.Comment;
import com.linkedin.linkedin.entity.Post;
import com.linkedin.linkedin.repository.CommentRepository;
import com.linkedin.linkedin.repository.PostRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;
    @Autowired
private PostRepository postRepository;

    public Comment createComment(Long postId, String postedBy, String content) {
        Optional<Post> optional = postRepository.findById(postId);
        if (optional.isPresent()) {
            Comment comment = new Comment();
            comment.setPost(optional.get());
            comment.setContent(content);
            comment.setPostedBy(postedBy);
            comment.setCreatedAt(new Date());

           return commentRepository.save(comment);
        }
        throw new EntityNotFoundException("post not found");
    }

    public List<Comment> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostId(postId);
    }

}
