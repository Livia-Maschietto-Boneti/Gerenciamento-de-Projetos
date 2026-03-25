package atividade.dudaeliv2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import atividade.dudaeliv2.Model.ProjetoModel;

public interface ProjetoRepository extends JpaRepository<ProjetoModel, Long> {

}