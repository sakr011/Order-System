package com.example.ordersystem.common;

import java.util.List;

public interface Mapper <T, M> {

    T modelToDTO(M model);
    M dtoToModel(T dto);

    List<M> dtosToModels(List<T> dtos);
    List<T> modelsToDTOs(List<M> models);
}