/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package BOs;

import DTOS.OperadorDTO;
import java.util.List;

/**
 *
 * @author Jaime
 */
public interface IOperadorBO {
    
     public abstract List<OperadorDTO> consultarTodos();
}
