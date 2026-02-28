package com.example.userServiceNew.service;

import com.example.userServiceNew.controller.UserController;
import com.example.userServiceNew.dto.Response;
import com.example.userServiceNew.dto.UserDto;
import com.example.userServiceNew.dto.UserResponseDto;
import com.example.userServiceNew.model.User;
import com.example.userServiceNew.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserCRUDService implements CRUDServiceUser<UserDto>{

    private final UserRepository userRepository;

    @Override
    public UserResponseDto getById(Integer id) {
        try{
            User user = userRepository.findById(id).orElseThrow();
            UserDto userDto = mapToDto(user);
            UserResponseDto response =  new UserResponseDto(0, userDto, null);

            response.add(linkTo(methodOn(UserController.class).getUserById(id)).withSelfRel());
            response.add(linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users"));
            return response;
        }catch(Exception e){
            return new UserResponseDto(1,null, List.of(e.toString()));
        }

    }

    @Override
    public Collection<UserResponseDto> getAll() {
        try{
            return userRepository.findAll().stream()
                    .map(user -> {
                        UserDto userDto = mapToDto(user);
                        UserResponseDto response =  new UserResponseDto(0, userDto, null);

                        response.add(linkTo(methodOn(UserController.class).getUserById(user.getId())).withSelfRel());
                        return response;
                    })
                    .toList();
        }catch (Exception e){
            return Collections.emptyList();
        }

    }

    @Override
    public Response create(UserDto userDto) {
        try{
            if(userDto.getNameUser() != null && userDto.getEmail() != null &&
                    userDto.getAge() != null){
                log.info("Create");
                User user = userRepository.save(mapToEntity(userDto));
                Response response = new Response(0,"Пользователь сохранен",null);

                response.add(linkTo(methodOn(UserController.class).createUser(null)).withSelfRel());
                response.add(linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users"));
                response.add(linkTo(methodOn(UserController.class).updateUser(user.getId(), null)).withRel("update"));
                response.add(linkTo(methodOn(UserController.class).deleteUser(user.getId())).withRel("delete"));
                return response;
            }
        }catch (Exception e){
            return new Response(1,
                    "Произошла ошибка при попытке сохранения пользователя",
                    List.of(e.toString()));
        }
        return new Response(1,
                "Произошла ошибка при попытке сохранения пользователя",
                List.of("Не все данные были заполнены"));
    }

    @Override
    public Response update(Integer id, UserDto userDto) {
        try {
            log.info("Update");
            userDto.setId(id);
            userRepository.save(mapToEntity(userDto));
            Response response = new Response(0,"Пользователь обновлен",null);

            response.add(linkTo(methodOn(UserController.class).updateUser(id, null)).withSelfRel());
            response.add(linkTo(methodOn(UserController.class).getUserById(id)).withRel("user"));
            response.add(linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users"));
            return response;

        }catch (Exception e){
            return new Response(1,
                    "Произошла ошибка при попытке обновления пользователя",
                    List.of(e.toString()));
        }
    }

    @Override
    public Response delete(Integer id) {
        try {
            if(userRepository.findById(id).isPresent()){
                log.info("Delete");
                userRepository.deleteById(id);
                Response response = new Response(0,"Пользователь удален", null);

                response.add(linkTo(methodOn(UserController.class).deleteUser(id)).withSelfRel());
                response.add(linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users"));
                response.add(linkTo(methodOn(UserController.class).createUser(null)).withRel("create"));
                return response;
            }
        }catch (Exception e){
            return new Response(1,
                    "Произошла ошибка при попытке удаления пользователя",
                    List.of(e.toString()));
        }
        return new Response(1,
                "Удаление пользователя не возможно",
                List.of("Пользователя с таким id не существует"));
    }


    public static User mapToEntity(UserDto userDto){
        User user = new User();
        user.setId(userDto.getId());
        user.setNameUser(userDto.getNameUser());
        user.setEmail(userDto.getEmail());
        user.setAge(userDto.getAge());
        user.setCreateAt(userDto.getCreateAt());
        return user;
    }

    public static UserDto mapToDto(User user){
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setNameUser(user.getNameUser());
        userDto.setEmail(user.getEmail());
        userDto.setAge(user.getAge());
        userDto.setCreateAt(user.getCreateAt());
        return userDto;
    }
}
