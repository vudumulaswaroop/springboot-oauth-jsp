package com.example.app.repository;
import com.example.app.model.Machine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MachineRepository extends JpaRepository<Machine,String> {
  List<Machine> findByPlant(String plant);
}