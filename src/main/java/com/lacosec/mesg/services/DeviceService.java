package com.lacosec.mesg.services;
import com.google.cloud.firestore.DocumentSnapshot;
import com.lacosec.mesg.models.Account;
import com.lacosec.mesg.utils.IdUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
public class DeviceService {

    @Autowired
    DataService dataService;

    @Autowired
    FCMService fcmService;

    private static final String collectionName = "accounts";


    public void registerDevice(String pubKey, String token) {
        DocumentSnapshot accountFetchedDocument = null;
        String pubKeyHash = IdUtil.keyToId(pubKey);
        accountFetchedDocument = dataService.get(collectionName, pubKeyHash);
        List<String> tokens = new ArrayList<>();
        Account account = null;
        if (accountFetchedDocument == null || !accountFetchedDocument.exists()) {
            account = new Account(pubKey, tokens);
        } else {
            account = accountFetchedDocument.toObject(Account.class);
        }
        if(account != null) {
            if(!account.getDeviceTokens().contains(token)) {
                account.getDeviceTokens().add(token);
                dataService.set(collectionName, pubKeyHash, account);
            }
        }
    }


    public boolean sendMessage(String pubKey, String message) {
        String pubKeyHash = IdUtil.keyToId(pubKey);
        DocumentSnapshot accountFetchedDocument = dataService.get(collectionName, pubKeyHash);
        if(accountFetchedDocument == null) {
            return false;
        }
        Account account = accountFetchedDocument.toObject(Account.class);
        Map<String,String> map = new HashMap<>();
        map.put("message", message);
        if(account != null) {
            List<String> tokens = account.getDeviceTokens();
            if(!ObjectUtils.isEmpty(tokens)) {
                tokens.forEach(token -> fcmService.sendMessage(map, token));
            } else  {
                return false;
            }
        } else
            return false;
        return true;
    }
}
