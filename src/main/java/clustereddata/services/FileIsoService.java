package clustereddata.services;

import clustereddata.models.CodeIso;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
class FileIsoService {
    private final String PATH="src/main/resources/static/devises.csv";

    public List<CodeIso> loadCodeIsos() {
        List<CodeIso> CodeIsos = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                CodeIsos.add(csvToCodeIso(line));
            }
        } catch (IOException e) {
            System.err.println("Erreur de lecture du fichier : " + e.getMessage());
        }

        return CodeIsos;
    }

    private CodeIso csvToCodeIso(String line) throws IndexOutOfBoundsException {
        // Format : Code_ISO,Nom,Symbole,Pays
        String[] parts = line.split(",", 4);
        if(parts.length==0)
            return null;
        return new CodeIso(parts[0],parts[1],parts[2],parts[3]);
    }

}
