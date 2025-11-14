package clustereddata.services;

import clustereddata.models.CodeIso;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
class CodeIsoService {

    private final FileIsoService fileIsoService;

    private List<CodeIso> codeIsoList;


    public CodeIsoService(FileIsoService fileIsoService) {
        this.fileIsoService = fileIsoService;
    }

    @PostConstruct
    void init() {
        codeIsoList=this.fileIsoService.loadCodeIsos();
        codeIsoList.forEach(codeIso->{
           System.out.println(codeIso.getCodeISO());
           System.out.println(codeIso.getNom());
           System.out.println(codeIso.getSymbole());
           System.out.println(codeIso.getPays());
        });
    }

    public List<CodeIso> getCodeIsos() {
        return codeIsoList;
    }

    public boolean  isExist(String codeIso) {
        return codeIsoList.stream()
                .anyMatch(codeIso1 -> codeIso1.getCodeISO().equals(codeIso));
    }


}
