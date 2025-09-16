package se.jensen.yuki.databasedemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.jensen.yuki.databasedemo.model.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {
}
