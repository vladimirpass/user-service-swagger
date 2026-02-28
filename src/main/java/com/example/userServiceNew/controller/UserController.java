package com.example.userServiceNew.controller;

import com.example.userServiceNew.dto.Response;
import com.example.userServiceNew.dto.UserDto;
import com.example.userServiceNew.dto.UserResponseDto;
import com.example.userServiceNew.service.UserCRUDService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


import java.util.Collection;

@Tag(name = "main_methods")
@RequestMapping("/users")
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserCRUDService userService;

    @Operation(
            summary = "Создает нового пользователя",
            description = "Создает нового пользователя в БД"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пользователь успешно создан",
                    content = @Content(schema = @Schema(implementation = Response.class))),
            @ApiResponse(responseCode = "400", description = "Некорректные данные пользователя",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    @PostMapping
    public Response createUser(@RequestBody UserDto userDto){
        return userService.create(userDto);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Получить пользователя по ID",
            description = "Возвращает информацию о пользователе по его идентификатору")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пользователь найден",
                    content = @Content(schema = @Schema(implementation = UserResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Пользователь не найден",
                    content = @Content(schema = @Schema(implementation = UserResponseDto.class)))
    })
    public UserResponseDto getUserById(@PathVariable Integer id) {
        return userService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Получить всех пользователей",
            description = "Возвращает список всех пользователей в системе")
    @ApiResponse(responseCode = "200", description = "Список пользователей успешно получен",
            content = @Content(schema = @Schema(implementation = UserResponseDto.class)))
    public Collection<UserResponseDto> getAllUsers(){
        return userService.getAll();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить пользователя",
            description = "Удаляет пользователя по его идентификатору")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пользователь успешно удален",
                    content = @Content(schema = @Schema(implementation = Response.class))),
            @ApiResponse(responseCode = "404", description = "Пользователь не найден",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public Response deleteUser(@PathVariable Integer id){
        return userService.delete(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить пользователя",
            description = "Обновляет информацию о существующем пользователе")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пользователь успешно обновлен",
                    content = @Content(schema = @Schema(implementation = Response.class))),
            @ApiResponse(responseCode = "404", description = "Пользователь не найден",
                    content = @Content(schema = @Schema(implementation = Response.class)))
    })
    public Response updateUser(@PathVariable Integer id,@RequestBody UserDto userDto){
        return userService.update(id, userDto);
    }

}
