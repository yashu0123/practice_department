package config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelConfig {

    private  final ModelMapper modelMapper;

    ModelConfig(ModelMapper modelMapper)
    {
        this.modelMapper = modelMapper;
    }
}
