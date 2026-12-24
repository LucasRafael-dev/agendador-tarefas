package com.agendadordetarefas.agendador_tarefas.business.mapper;

import com.agendadordetarefas.agendador_tarefas.business.dto.TarefasDTO;
import com.agendadordetarefas.agendador_tarefas.infraestructure.entity.TarefasEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TarefaUptadeConverter {

    void uptadeTarefas(TarefasDTO dto, @MappingTarget TarefasEntity entity);
}
