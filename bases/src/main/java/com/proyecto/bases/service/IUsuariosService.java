package com.proyecto.bases.service;

import java.util.List;
import org.bson.types.ObjectId;
import com.proyecto.bases.model.UsuariosModel;

public interface IUsuariosService {
    
    UsuariosModel crearUsuario(UsuariosModel usuario);   
    List<UsuariosModel> listarUsuarios();   
    UsuariosModel buscarUsuarioPorId(ObjectId id);
    UsuariosModel actualizarUsuario(ObjectId id, UsuariosModel usuario);
    void eliminarUsuario(ObjectId id);
}
