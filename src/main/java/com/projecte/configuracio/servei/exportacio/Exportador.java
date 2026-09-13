package com.projecte.configuracio.servei.exportacio;

import java.io.File;
import java.io.IOException;

public interface Exportador {
    void exportar(Object dades, File fitxer) throws IOException;
}
