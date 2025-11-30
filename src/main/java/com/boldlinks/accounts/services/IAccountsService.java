package com.boldlinks.accounts.services;

import com.boldlinks.accounts.dto.CustomerDto;

public interface IAccountsService {
    /*
    *
    *@param customerDto - CustomerDto Object
    *
    */

    void createAccount(CustomerDto customerDto);

    /*
     *
     *@param mobileNumber - input mobile Number
     *
     */
    CustomerDto fetchAccount(String mobileNumber);


    /*
     *
     *@param customerDto - customer object
     *
     */
    boolean updateAccount(CustomerDto customerDto);

    /*
     *
     *@param customerDto - customer object
     *
     */
    boolean deleteAccount(String mobileNumber);
}
