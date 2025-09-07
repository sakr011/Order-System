package com.example.ordersystem.common;

import java.util.List;
import java.util.stream.Collectors;

public abstract class BaseMapper <T, M> implements Mapper<T, M> {

    @Override
    public List<M> dtosToModels(List<T> dtos) {
        return dtos.stream().map(this::dtoToModel).collect(Collectors.toList());
    }

    @Override
    public List<T> modelsToDTOs(List<M> models) {
        return models.stream().map(this::modelToDTO).collect(Collectors.toList());
    }
}
