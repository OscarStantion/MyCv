//MI REPOSITORIO DEL CV
package com.backend.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.backend.model.Cv;

public interface CvRepository extends JpaRepository<Cv, Long> {

}