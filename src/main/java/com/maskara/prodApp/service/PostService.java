package com.maskara.prodApp.service;

import com.maskara.prodApp.dto.PostDto;

import java.util.List;

public interface PostService {

    List<PostDto> getAllPosts();

    PostDto createNewPosts(PostDto inputPost);


    PostDto getPostById(Long postId);
}
