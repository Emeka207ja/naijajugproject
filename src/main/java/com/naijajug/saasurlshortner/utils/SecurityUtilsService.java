package com.naijajug.saasurlshortner.utils;

import com.naijajug.saasurlshortner.auth.AuthUserDetails;
import com.naijajug.saasurlshortner.dto.proxy.CustomerProxy;
import com.naijajug.saasurlshortner.dto.proxy.UserProxy;
import com.naijajug.saasurlshortner.enums.Roles;
import com.naijajug.saasurlshortner.enums.UserType;
import com.naijajug.saasurlshortner.exceptions.AccessDeniedException;
import com.naijajug.saasurlshortner.repository.CustomerRepository;
import com.naijajug.saasurlshortner.repository.UserModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class SecurityUtilsService {
    private final UserModelRepository userModelRepository;
    private final CustomerRepository customerRepository;

    public Optional<UserProxy> getPrincipal(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) return Optional.empty();
        AuthUserDetails authUserDetails = (AuthUserDetails) auth.getPrincipal();
        if (authUserDetails == null) return  Optional.empty();

        UUID userId = UUID.fromString(authUserDetails.getUsername());

        Set<Roles> userRoles = userModelRepository.getUserRoles(userId);
        Optional<UserProxy> optionalUserProxy = userModelRepository.findUserById(userId);

        if (optionalUserProxy.isEmpty()){
            return  Optional.empty();
        }
        UserProxy userProxy = optionalUserProxy.get();
        userProxy.setRoles(userRoles);
        return Optional.of(userProxy);
    }

    public UserProxy getSecurityPrincipal(){
        Optional<UserProxy> userProxyOptional = getPrincipal();
        if (userProxyOptional.isEmpty()) throw new AccessDeniedException("Error occurred!");
        return userProxyOptional.get();
    }
    public CustomerProxy getAuthenticatedCustomer(){
        UserProxy loggedInUser = getSecurityPrincipal();
       validateCustomerInRole();
       Optional<CustomerProxy> customerProxyOptional = customerRepository.findCustomerByUserId(loggedInUser.getId());
       if (customerProxyOptional.isEmpty()) throw  new AccessDeniedException("Invalid credentials!");
       return  customerProxyOptional.get();
    }

    public void validateSystemAdminInRole(){
        UserProxy loggedInUser = getSecurityPrincipal();
        if (!loggedInUser.getRoles().contains(Roles.SYSTEM_ADMIN)) throw new AccessDeniedException("Unauthorized to perform this action!");
    }



    public void validateCustomerInRole(){
        UserProxy loggedInUser = getSecurityPrincipal();
        if (!loggedInUser.getRoles().contains(Roles.USER)) throw new AccessDeniedException("Unauthorized to perform this action!");
    }

}
