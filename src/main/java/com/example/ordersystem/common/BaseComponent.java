package com.example.ordersystem.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseComponent {

    protected final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    // Not found
    protected static final String PART_NOT_FOUND_ERROR = "Could not find part with ID: %d";
    protected static final String ORDER_NOT_FOUND_ERROR = "Could not find order with ID: %d";
    protected static final String SUBASSEMBLY_NOT_FOUND_ERROR = "Could not find subassembly with ID: %d";
    protected static final String MACHINE_NOT_FOUND_ERROR = "Could not find machine with ID: %d";
    protected static final String CUSTOMER_NOT_FOUND_ERROR = "Could not find customer with ID: %d";
    protected static final String ADDRESS_NOT_FOUND_ERROR = "Could not find address with ID: %d";

    // Already deleted
    protected static final String PART_DELETION_EXCEPTION = "Part with ID: %d has already been deleted.";
    protected static final String ORDER_DELETION_EXCEPTION = "Order with ID: %d has already been deleted.";
    protected static final String SUBASSEMBLY_DELETION_EXCEPTION = "Subassembly with ID: %d has already been deleted.";
    protected static final String MACHINE_DELETION_EXCEPTION = "Machine with ID: %d has already been deleted.";
    protected static final String CUSTOMER_DELETION_EXCEPTION = "Customer with ID: %d has already been deleted.";
    protected static final String ADDRESS_DELETION_EXCEPTION = "Address with ID: %d has already been deleted.";
}