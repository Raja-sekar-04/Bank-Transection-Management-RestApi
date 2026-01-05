package  com.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.model.BankModel;

public interface BankRepository extends JpaRepository<BankModel, Long> {
}
