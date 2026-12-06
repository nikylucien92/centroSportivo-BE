package it.mapper;

import it.dto.UtenteDto;
import it.model.Utente;
import org.springframework.stereotype.Component;
import org.modelmapper.ModelMapper;

@Component
public class UtenteMapper extends AbstractConverter<Utente, UtenteDto> {
    final private ModelMapper mapper=new ModelMapper();

//quando esegue il costruttore di mapper , e converti da Utente a UtenteDto , skippa le regole
	// di non mappare listaPrenotazioni e password
	public UtenteMapper() {
		mapper.typeMap(Utente.class, UtenteDto.class)
				.addMappings(m -> {
					m.skip(UtenteDto::setListaPrenotazioni);
					m.skip(UtenteDto::setPassword);
				});
	}

    @Override
    public Utente toEntity(UtenteDto dto) {
        return mapper.map(dto, Utente.class);
    }

    @Override
    public UtenteDto toDTO(Utente entity) {
        return mapper.map(entity, UtenteDto.class);
    }

	public UtenteDto toDTOAdmin(Utente entity) {
		return mapper.map(entity, UtenteDto.class);
	}
}
