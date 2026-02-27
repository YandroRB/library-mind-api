package com.yandrocode.sisbook.repository;

import com.yandrocode.sisbook.model.Loan;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<@NonNull Loan,@NonNull Long> {
}
