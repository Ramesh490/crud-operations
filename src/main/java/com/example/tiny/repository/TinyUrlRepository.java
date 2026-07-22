package com.example.tiny.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.tiny.entity.TinyUrl;

@Repository
public interface TinyUrlRepository extends JpaRepository<TinyUrl,Long>{
	
	 Optional<TinyUrl> findByShortCode(String shortCode);
	    Optional<TinyUrl> findByLongUrl(String longUrl);

}
