package com.lacosec.mesg.controllers;

import com.lacosec.mesg.dtos.DeviceRegisterRequest;
import com.lacosec.mesg.dtos.DeviceRegisterResponse;
import com.lacosec.mesg.models.AuthHolder;
import com.lacosec.mesg.services.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/device")
public class DeviceController {

    @Autowired
    DeviceService deviceService;

    @PostMapping(path = "/register")
    public DeviceRegisterResponse registerDevice(@RequestBody DeviceRegisterRequest deviceRegisterRequest,
                                                 @RequestAttribute("authHolder") AuthHolder authHolder) {
        deviceService.registerDevice(authHolder.publicKey(), deviceRegisterRequest.deviceToken());
        return new DeviceRegisterResponse(true);
    }

}
