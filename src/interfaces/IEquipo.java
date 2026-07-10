package interfaces;

import dominio.Equipo;

public interface IEquipo {
    Equipo consultarPorCodigo(String codigo);
}
