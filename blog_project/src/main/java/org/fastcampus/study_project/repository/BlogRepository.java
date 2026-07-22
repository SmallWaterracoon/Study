package org.fastcampus.study_project.repository;

import org.fastcampus.study_project.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {
}
