package ai.vibha.aihrchatbot.repository;

import ai.vibha.aihrchatbot.entity.UploadedFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UploadedFileRepository extends JpaRepository<UploadedFile, String>{
    void deleteByDocId(String docId);
}

