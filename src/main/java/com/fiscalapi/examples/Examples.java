package com.fiscalapi.examples;

//package com.fiscalapi;
//
//public class Main {
//    public static void main(String[] args) {
//        Examples examples = new Examples();
//        examples.run();
//    }
//}


public class Examples {
    public void run() {

        System.out.printf("%s\n", "Hello Fiscalapi!");

        // FiscalApiSettings settings = new FiscalApiSettings();
        // settings.setDebugMode(true);
        // settings.setApiUrl("https://test.fiscalapi.com");
        // settings.setApiKey("<api-key>");
        // settings.setTenant("<tenant-key>");



        // FiscalApiClient client = FiscalApiClient.create(settings);

        //region Personas (emisores/clientes/empresas, receptores/clientes/empresas, usuarios)

//        // ***Listar personas: pageNumber=1, pageSize=2 ***//
//        ApiResponse<PagedList<Person>> apiResponse = client.getPersonService().getList(1,2);
//        System.out.println(apiResponse);

//        // ***Obtener persona por id ***//
//        ApiResponse<Person> apiResponse = client.getPersonService().getById("3a12e4b6-642b-4a6b-ba73-c814e4c2c873",false);
//        System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Crear persona ***//
//
//        Person person = new Person();
//        person.setLegalName("MI EMPRESA");
//        person.setEmail("john.doe@fiscalapi.com");
//        person.setPassword("Password123!");
//        ApiResponse<Person> apiResponse = client.getPersonService().create(person);
//        System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Actualizar persona ***//
//        Person person = new Person();
//        person.setId("ca3df64a-2ecc-47b0-899d-38c29141979e");
//        person.setLegalName("KARLA FUENTE NOLASCO"); // Razón social sin regimen de capital.
//        person.setSatCfdiUseId("G03"); // Gastos en general
//        person.setSatTaxRegimeId("601"); // General de Ley Personas Morales
//        person.setZipCode("01160"); // Código postal de la constancia de situación fiscal.
//        ApiResponse<Person> apiResponse = client.getPersonService().update(person);
//        System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Eliminar persona ***//
//        ApiResponse<Boolean> apiResponse = client.getPersonService().delete("ca3df64a-2ecc-47b0-899d-38c29141979e");
//        System.out.println(apiResponse);

// region Datos de empleador
        //Obtener datos de empleador
        // ApiResponse<EmployerData> apiResponse = client.getPersonService().getEmployerService().getById("bd199ed8-02ef-47c0-919c-9479dd8ecae7");
        // System.out.println(apiResponse);

        //Crear datos de empleador
        // String personId = "bd199ed8-02ef-47c0-919c-9479dd8ecae7";

        // EmployerData employerData = new EmployerData();
        // employerData.setPersonId(personId);
        // employerData.setEmployerRegistration("B5510768108");
        // employerData.setOriginEmployerTin("URE180429TM6");
        // ApiResponse<EmployerData> apiResponse = client.getPersonService().getEmployerService().create(employerData);
        // System.out.println(apiResponse);

        // //Actualizar datos de empleador
        // String personId = "bd199ed8-02ef-47c0-919c-9479dd8ecae7";

        // EmployerData employerData = new EmployerData();
        // employerData.setPersonId(personId);
        // employerData.setEmployerRegistration("ADSFGSD234324");
        // employerData.setOriginEmployerTin("ARE180429TM6");

        // ApiResponse<EmployerData> apiResponse = client.getPersonService().getEmployerService().update(employerData);
        // System.out.println(apiResponse);

        //Eliminar datos de empleador
        //ApiResponse<Boolean> apiResponse = client.getPersonService().getEmployerService().Delete("0e82a655-5f0c-4e07-abab-8f322e4123ef");
        //System.out.println(apiResponse);
    // endregion

    //region Datos de empleado
        //Datos de empleado
        //Obtener datos de empleado
        //ApiResponse<EmployeeData> apiResponse = client.getPersonService().getEmployerService().GetById("0e82a655-5f0c-4e07-abab-8f322e4123ef");
        //System.out.println(apiResponse);

        // //Crear datos de empleado
        // EmployeeData employeeData = new EmployeeData();

        // employeeData.setEmployerPersonId("0e82a655-5f0c-4e07-abab-8f322e4123ef");
        // employeeData.setEmployeePersonId("bd199ed8-02ef-47c0-919c-9479dd8ecae7");
        // employeeData.setEmployeeNumber("12345");
        // employeeData.setSatContractTypeId("01");
        // employeeData.setSatTaxRegimeTypeId("02");
        // employeeData.setSatPaymentPeriodicityId("04");
        // employeeData.setSatPayrollStateId("JAL");
        // employeeData.setSocialSecurityNumber("123456789012345");
        // employeeData.setLaborRelationStartDate(OptUtil.parseLocalDateTime("2023-01-15T00:00:00"));
        // employeeData.setSatWorkdayTypeId("01");
        // employeeData.setSatJobRiskId("1");
        // employeeData.setSatBankId("002");
        // employeeData.setSatUnionizedStatusId("No");
        // employeeData.setDepartment("Recursos Humanos");
        // employeeData.setPosition("Analista de Nóminas");
        // employeeData.setSeniority("P54W");
        // employeeData.setBankAccount("12345678901234567890");
        // employeeData.setBaseSalaryForContributions(new BigDecimal("490.22"));
        // employeeData.setIntegratedDailySalary(new BigDecimal("146.47"));

        // ApiResponse<EmployeeData> apiResponse = client.getPersonService().getEmployeeService().create(employeeData);
        // System.out.println(apiResponse);

        // //Actualizar datos de empleado
        // EmployeeData employeeData = new EmployeeData();

        // employeeData.setEmployerPersonId("0e82a655-5f0c-4e07-abab-8f322e4123ef");
        // employeeData.setEmployeePersonId("bd199ed8-02ef-47c0-919c-9479dd8ecae7");
        // employeeData.setEmployeeNumber("786535");
        // employeeData.setSatContractTypeId("01");
        // employeeData.setSatTaxRegimeTypeId("02");
        // employeeData.setSatPaymentPeriodicityId("04");
        // employeeData.setSatPayrollStateId("CMX");
        // employeeData.setSocialSecurityNumber("0987654321");
        // employeeData.setLaborRelationStartDate(OptUtil.parseLocalDateTime("2023-03-23T00:00:00"));
        // employeeData.setSatWorkdayTypeId("01");
        // employeeData.setSatJobRiskId("1");
        // employeeData.setSatBankId("002");
        // employeeData.setSatUnionizedStatusId("No");
        // employeeData.setDepartment("Desarrollo de Software");
        // employeeData.setPosition("Desarrollador");
        // employeeData.setSeniority("P12W");
        // employeeData.setBankAccount("78957868");
        // employeeData.setBaseSalaryForContributions(new BigDecimal("490.22"));
        // employeeData.setIntegratedDailySalary(new BigDecimal("146.47"));

        // ApiResponse<EmployeeData> apiResponse = client.getPersonService().getEmployeeService().update(employeeData);
        // System.out.println(apiResponse);

        //Eliminar datos de empleado
        // ApiResponse<Boolean> apiResponse = client.getPersonService().getEmployeeService().delete("bd199ed8-02ef-47c0-919c-9479dd8ecae7");
        // System.out.println(apiResponse);
    // endregion
        //endregion

        //region Certificados (sellos SAT)

//        // ***Listar certificados (sellos SAT): pageNumber=1, pageSize=2 ***//
//        ApiResponse<PagedList<TaxFile>> apiResponse = client.getTaxFileService().getList(1,2);
//        System.out.println(apiResponse);


//        // ***Obtener certificado por Id (sellos SAT) ***//
//        ApiResponse<TaxFile> apiResponse = client.getTaxFileService().getById("02713656-e27e-4be7-8b4b-c5e8a32794ed",false);
//        System.out.printf("apiResponse: %s\n", apiResponse);



//        // ***Obtener certificados por defecto (sellos SAT) de una persona (default values) ***//
//         ApiResponse<List<TaxFile>> apiResponse = client.getTaxFileService().getDefaultValues("3a12e4b6-642b-4a6b-ba73-c814e4c2c873");
//         System.out.printf("apiResponse: %s\n", apiResponse);

//        // ***Obtener ids de los certificados por defecto (sellos SAT) de una persona (default references) ***//
//         ApiResponse<List<TaxFile>> apiResponse = client.getTaxFileService().getDefaultReferences("3a12e4b6-642b-4a6b-ba73-c814e4c2c873");
//         System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Subir certificados (sellos SAT) de una persona (KARLA FUENTE NOLASCO) se deben enviar dos peticiones, una para cada archivo***//
//
//        //Subir archivo .cer (certificado)
//        TaxFile archivoCer = new TaxFile();
//        archivoCer.setPersonId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
//        archivoCer.setTin("FUNK671228PH6");
//        archivoCer.setBase64File("MIIFgDCCA2igAwIBAgIUMzAwMDEwMDAwMDA1MDAwMDM0NDYwDQYJKoZIhvcNAQELBQAwggErMQ8wDQYDVQQDDAZBQyBVQVQxLjAsBgNVBAoMJVNFUlZJQ0lPIERFIEFETUlOSVNUUkFDSU9OIFRSSUJVVEFSSUExGjAYBgNVBAsMEVNBVC1JRVMgQXV0aG9yaXR5MSgwJgYJKoZIhvcNAQkBFhlvc2Nhci5tYXJ0aW5lekBzYXQuZ29iLm14MR0wGwYDVQQJDBQzcmEgY2VycmFkYSBkZSBjYWxpejEOMAwGA1UEEQwFMDYzNzAxCzAJBgNVBAYTAk1YMRkwFwYDVQQIDBBDSVVEQUQgREUgTUVYSUNPMREwDwYDVQQHDAhDT1lPQUNBTjERMA8GA1UELRMIMi41LjQuNDUxJTAjBgkqhkiG9w0BCQITFnJlc3BvbnNhYmxlOiBBQ0RNQS1TQVQwHhcNMjMwNTE4MTQzNTM3WhcNMjcwNTE4MTQzNTM3WjCBpzEdMBsGA1UEAxMUS0FSTEEgRlVFTlRFIE5PTEFTQ08xHTAbBgNVBCkTFEtBUkxBIEZVRU5URSBOT0xBU0NPMR0wGwYDVQQKExRLQVJMQSBGVUVOVEUgTk9MQVNDTzEWMBQGA1UELRMNRlVOSzY3MTIyOFBINjEbMBkGA1UEBRMSRlVOSzY3MTIyOE1DTE5MUjA1MRMwEQYDVQQLEwpTdWN1cnNhbCAxMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAhNXbTSqGX6+/3Urpemyy5vVG2IdP2v7v001+c4BoMxEDFDQ32cOFdDiRxy0Fq9aR+Ojrofq8VeftvN586iyA1A6a0QnA68i7JnQKI4uJy+u0qiixuHu6u3b3BhSpoaVHcUtqFWLLlzr0yBxfVLOqVna/1/tHbQJg9hx57mp97P0JmXO1WeIqi+Zqob/mVZh2lsPGdJ8iqgjYFaFn9QVOQ1Pq74o1PTqwfzqgJSfV0zOOlESDPWggaDAYE4VNyTBisOUjlNd0x7ppcTxSi3yenrJHqkq/pqJsRLKf6VJ/s9p6bsd2bj07hSDpjlDC2lB25eEfkEkeMkXoE7ErXQ5QCwIDAQABox0wGzAMBgNVHRMBAf8EAjAAMAsGA1UdDwQEAwIGwDANBgkqhkiG9w0BAQsFAAOCAgEAHwYpgbClHULXYhK4GNTgonvXh81oqfXwCSWAyDPiTYFDWVfWM9C4ApxMLyc0XvJte75Rla+bPC08oYN3OlhbbvP3twBL/w9SsfxvkbpFn2ZfGSTXZhyiq4vjmQHW1pnFvGelwgU4v3eeRE/MjoCnE7M/Q5thpuog6WGf7CbKERnWZn8QsUaJsZSEkg6Bv2jm69ye57ab5rrOUaeMlstTfdlaHAEkUgLX/NXq7RbGwv82hkHY5b2vYcXeh34tUMBL6os3OdRlooN9ZQGkVIISvxVZpSHkYC20DFNh1Bb0ovjfujlTcka81GnbUhFGZtRuoVQ1RVpMO8xtx3YKBLp4do3hPmnRCV5hCm43OIjYx9Ov2dqICV3AaNXSLV1dW39Bak/RBiIDGHzOIW2+VMPjvvypBjmPv/tmbqNHWPSAWOxTyMx6E1gFCZvi+5F+BgkdC3Lm7U0BU0NfvsXajZd8sXnIllvEMrikCLoI/yurvexNDcF1RW/FhMsoua0eerwczcNm66pGjHm05p9DR6lFeJZrtqeqZuojdxBWy4vH6ghyJaupergoX+nmdG3JYeRttCFF/ITI68TeCES5V3Y0C3psYAg1XxcGRLGd4chPo/4xwiLkijWtgt0/to5ljGBwfK7r62PHZfL1Dp+i7V3w7hmOlhbXzP+zhMZn1GCk7KY=");
//        archivoCer.setFileType(0); // 0 para certificado
//        archivoCer.setPassword("12345678a");
//
//        ApiResponse<TaxFile> apiResponseCer = client.getTaxFileService().create(archivoCer);
//        System.out.printf("apiResponse: %s\n", apiResponseCer);
//
//
//        //Subir archivo .key (clave privada)
//        TaxFile archivoKey = new TaxFile();
//        archivoKey.setPersonId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
//        archivoKey.setTin("FUNK671228PH6");
//        archivoKey.setBase64File("MIIFDjBABgkqhkiG9w0BBQ0wMzAbBgkqhkiG9w0BBQwwDgQIAgEAAoIBAQACAggAMBQGCCqGSIb3DQMHBAgwggS9AgEAMASCBMh4EHl7aNSCaMDA1VlRoXCZ5UUmqErAbucRBAKNQXH8t8gVCl/ItHMI2hMJ76QOECOqEi1Y89cDpegDvh/INXyMsXbzi87tfFzgq1O+9ID6aPWGg+bNGADXyXxDVdy7Nq/SCdoXvo66MTYwq8jyJeUHDHEGMVBcmZpD44VJCvLBxDcvByuevP4Wo2NKqJCwK+ecAdZc/8Rvd947SjbMHuS8BppfQWARVUqA5BLOkTAHNv6tEk/hncC7O2YOGSShart8fM8dokgGSyewHVFe08POuQ+WDHeVpvApH/SP29rwktSoiHRoL6dK+F2YeEB5SuFW9LQgYCutjapmUP/9TC3Byro9Li6UrvQHxNmgMFGQJSYjFdqlGjLibfuguLp7pueutbROoZaSxU8HqlfYxLkpJUxUwNI1ja/1t3wcivtWknVXBd13R06iVfU1HGe8Kb4u5il4a4yP4p7VT4RE3b1SBLJeG+BxHiE8gFaaKcX/Cl6JV14RPTvk/6VnAtEQ66qHJex21KKuiJo2JoOmDXVHmvGQlWXNjYgoPx28Xd5WsofL+n7HDR2Ku8XgwJw6IXBJGuoday9qWN9v/k7DGlNGB6Sm4gdVUmycMP6EGhB1vFTiDfOGQO42ywmcpKoMETPVQ5InYKE0xAOckgcminDgxWjtUHjBDPEKifEjYudPwKmR6Cf4ZdGvUWwY/zq9pPAC9bu423KeBCnSL8AQ4r5SVsW6XG0njamwfNjpegwh/YG7sS7sDtZ8gi7r6tZYjsOqZlCYU0j7QTBpuQn81Yof2nQRCFxhRJCeydmIA8+z0nXrcElk7NDPk4kYQS0VitJ2qeQYNENzGBglROkCl2y6GlxAG80IBtReCUp/xOSdlwDR0eim+SNkdStvmQM5IcWBuDKwGZc1A4v/UoLl7niV9fpl4X6bUX8lZzY4gidJOafoJ30VoY/lYGkrkEuz3GpbbT5v8fF3iXVRlEqhlpe8JSGu7Rd2cPcJSkQ1Cuj/QRhHPhFMF2KhTEf95c9ZBKI8H7SvBi7eLXfSW2Y0ve6vXBZKyjK9whgCU9iVOsJjqRXpAccaWOKi420CjmS0+uwj/Xr2wLZhPEjBA/G6Od30+eG9mICmbp/5wAGhK/ZxCT17ZETyFmOMo49jl9pxdKocJNuzMrLpSz7/g5Jwp8+y8Ck5YP7AX0R/dVA0t37DO7nAbQT5XVSYpMVh/yvpYJ9WR+tb8Yg1h2lERLR2fbuhQRcwmisZR2W3Sr2b7hX9MCMkMQw8y2fDJrzLrqKqkHcjvnI/TdzZW2MzeQDoBBb3fmgvjYg07l4kThS73wGX992w2Y+a1A2iirSmrYEm9dSh16JmXa8boGQAONQzQkHh7vpw0IBs9cnvqO1QLB1GtbBztUBXonA4TxMKLYZkVrrd2RhrYWMsDp7MpC4M0p/DA3E/qscYwq1OpwriewNdx6XXqMZbdUNqMP2viBY2VSGmNdHtVfbN/rnaeJetFGX7XgTVYD7wDq8TW9yseCK944jcT+y/o0YiT9j3OLQ2Ts0LDTQskpJSxRmXEQGy3NBDOYFTvRkcGJEQJItuol8NivJN1H9LoLIUAlAHBZxfHpUYx66YnP4PdTdMIWH+nxyekKPFfAT7olQ=");
//        archivoKey.setFileType(1); // 1 para llave privada
//        archivoKey.setPassword("12345678a");
//
//        ApiResponse<TaxFile> apiResponseKey = client.getTaxFileService().create(archivoKey);
//        System.out.printf("apiResponse: %s\n", apiResponseKey);


//        // ***Eliminar certificado o clave privada (Sellos) se deben enviar dos peticiones, una para cada archivo***//
//        ApiResponse<Boolean> apiResponseCer = client.getTaxFileService().delete("1cf1c0e3-af58-47fb-8e51-78afdecf53f2");
//        System.out.println(apiResponseCer);
//
//
//        ApiResponse<Boolean> apiResponseKey = client.getTaxFileService().delete("d3e5e24e-f198-4c95-aebe-4d93aac22b27");
//        System.out.println(apiResponseKey);

        //endregion

        //region Api-Keys

//        // ***Crear api-key***//
//        ApiKey apiKey = new ApiKey();
//        apiKey.setPersonId("3a12e4b6-642b-4a6b-ba73-c814e4c2c873");
//        apiKey.setDescription("api-key para cliente abc...");
//        ApiResponse<ApiKey> apiResponse = client.getApiKeyService().create(apiKey);
//        System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Actualizar/revokar api-key***//
//        ApiKey apiKey = new ApiKey();
//        apiKey.setId("1fe0fcdc-6634-4a74-86df-2e5e134bff9f");
//        apiKey.setDescription("api-key para cliente xwz...");
//        apiKey.setApiKeyStatus(1); // 0=inactiva | 1=activa
//        ApiResponse<ApiKey> apiResponse = client.getApiKeyService().update(apiKey);
//        System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Eliminar api-key***//
//        ApiResponse<Boolean> apiResponse = client.getApiKeyService().delete("1fe0fcdc-6634-4a74-86df-2e5e134bff9f");
//        System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Obtener api-key por id***//
//        ApiResponse<ApiKey> apiResponse = client.getApiKeyService().getById("1fe0fcdc-6634-4a74-86df-2e5e134bff9f",false);
//        System.out.printf("apiResponse: %s\n", apiResponse);

//        // ***Listar api-keys***//
//        ApiResponse<PagedList<ApiKey>> apiResponse = client.getApiKeyService().getList(1,2);
//        System.out.printf("apiResponse: %s\n", apiResponse);



        //endregion

        //region Productos

//        // ***Crear producto***//
//        Product product = new Product();
//        product.setDescription("Libro de Java sin impuestos");
//        product.setUnitPrice("100.75986");
//        ApiResponse<Product> apiResponse = client.getProductService().create(product);
//        System.out.printf("apiResponse: %s\n", apiResponse);


//         // ***Actualizar producto***//
//        Product product = new Product();
//        product.setId("f846e552-fcd1-489a-9674-cbae18116bdc");
//        product.setDescription("Libro de Java con Impuestos");
//        product.setUnitPrice("150.75");
//        product.setSatUnitMeasurementId("H87"); // Pieza
//        product.setSatProductCodeId("81111602"); // libros
//        product.setSatTaxObjectId("02"); // Si objeto de impuesto
//
//        // Impuestos del producto
//        List<ProductTax> taxes = new ArrayList<>();
//
//        ProductTax iva16 = new ProductTax();
//        iva16.setTaxId("002"); // IVA
//        iva16.setRate("0.160000"); // 16%
//        iva16.setTaxTypeId("Tasa"); //Tasa
//        iva16.setTaxFlagId("T"); // Traslado
//
//        ProductTax iva1067 = new ProductTax(); // Retención 2/3 partes iva
//        iva1067.setTaxId("002");
//        iva1067.setRate("0.010667");
//        iva1067.setTaxTypeId("Tasa");
//        iva1067.setTaxFlagId("T");
//
//        taxes.add(iva16);
//        taxes.add(iva1067);
//
//        product.setProductTaxes(taxes); // actualizar impuestos del producto
//
//        ApiResponse<Product> apiResponse = client.getProductService().update(product);
//        System.out.printf("apiResponse: %s\n", apiResponse);



//        // ***Obtener producto por id***//
//        ApiResponse<Product> apiResponse = client.getProductService().getById("114a4be5-fb65-40b2-a762-ff0c55c6ebfa", false);
//        System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Listar productos***//
//        ApiResponse<PagedList<Product>> apiResponse = client.getProductService().getList(1,2);
//        System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Eliminar producto por Id***//
//        ApiResponse<Boolean> apiResponse = client.getProductService().delete("c29b091c-8b26-4bf5-8d34-436d0acefe4e");
//        System.out.printf("apiResponse: %s\n", apiResponse);

        //endregion

        //region Catálogos del SAT

//        // ***Obtener catálogos disponibles: https://docs.fiscalapi.com/catalogs#equivalencia-entre-catalogos-del-sat-y-fiscalapi ***//
//        ApiResponse<List<String>> apiResponse = client.getCatalogService().getList();
//        System.out.printf("apiResponse: %s\n", apiResponse);

//        // ***Obtener un registro por Id de un catálogo específico ***//
//        ApiResponse<CatalogDto> apiResponse = client.getCatalogService().getRecordById("SatProductCodes","84111500");
//        System.out.printf("apiResponse: %s\n", apiResponse);


//        // ***Buscar un catálogo específico por criterio de búsqueda ***//

//        //Busca todos los registros que contengan 'Serv' en el catálogo 'SatProductCodes', inicia en la página 1 y con tamaño de página de 10 registros.
//        ApiResponse<PagedList<CatalogDto>> apiResponse = client.getCatalogService().searchCatalog("SatProductCodes", "Serv", 1, 10);
//        System.out.printf("apiResponse: %s\n", apiResponse);


        //endregion

         //region Facturas

        // ***Obtener una factura por Id***//
        //ApiResponse<Invoice> apiResponse = client.getInvoiceService().getById("1207c05b-9c4b-42ed-aa39-1fab4e993c7b",true);
        //System.out.printf("apiResponse: %s\n", apiResponse);

        // ***Listar facturas***//
        //    ApiResponse<PagedList<Invoice>> apiResponse = client.getInvoiceService().getList(1,3);
        //    System.out.printf("apiResponse: %s\n", apiResponse);


       /***Crear factura por valores. Vea: https://docs.fiscalapi.com/modes-of-operation ** */

    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setTypeCode("I");
    //    invoice.setSeries("F");
    //    invoice.setDate(OptUtil.parseLocalDateTime("2026-02-12T00:00:00"));
    //    invoice.setPaymentFormCode("01");
    //    invoice.setPaymentMethodCode("PUE");
    //    invoice.setExpeditionZipCode("42501");

    //    // Emisor
    //    InvoiceIssuer emisor = new InvoiceIssuer();
    //    emisor.setLegalName("KARLA FUENTE NOLASCO");
    //    emisor.setTin("FUNK671228PH6");
    //    emisor.setTaxRegimeCode("621");

    //    // Certificados emisor (sellos)
    //    List<TaxCredential> sellos = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0=Certificado (.cer) | 1 Clave privada (.key)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 0=Certificado (.cer) | 1 Clave privada (.key)
    //    key.setPassword(password);


    //    //asignar certificado y clave privada a la lista sellos
    //    sellos.add(cer);
    //    sellos.add(key);

    //    // Asignar sellos del emisor al emisor.
    //    emisor.setTaxCredentials(sellos);

    //    //Asignar el emisor a la factura
    //    invoice.setIssuer(emisor);


    //    // Receptor
    //    InvoiceRecipient receptor = new InvoiceRecipient();
    //    receptor.setLegalName("ESCUELA KEMPER URGATE"); // Razón social
    //    receptor.setTin("EKU9003173C9"); // RFC
    //    receptor.setZipCode("42501");
    //    receptor.setTaxRegimeCode("601");
    //    receptor.setCfdiUseCode("G01");
    //    receptor.setEmail("someone@somewhere.com");

    //    invoice.setRecipient(receptor);

    //    // Productos / Servicios de la factura.

    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();

    //    item.setItemCode("01010101");
    //    item.setQuantity(new BigDecimal("9.5"));
    //    item.setUnitOfMeasurementCode("E48");
    //    item.setDescription("Invoicing software as a service.");
    //    item.setUnitPrice(new BigDecimal("3587.75"));
    //    item.setTaxObjectCode("02");
    //    item.setItemSku("7506022301697");
    //    item.setDiscount(new BigDecimal("255.85"));

    //    // impuestos del producto

    //    List<ItemTax> taxes = new ArrayList<>();
    //    ItemTax iva = new ItemTax();
    //    iva.setTaxCode("002"); // iva
    //    iva.setTaxTypeCode("Tasa"); // Tasa
    //    iva.setTaxRate(new BigDecimal("0.160000")); // 16%
    //    iva.setTaxFlagCode("T"); // T = Traslado | R = Retención

    //    //Agrega iva a los impuestos
    //    taxes.add(iva);

    //    //Agrega la lista de impuestos al producto.
    //    item.setItemTaxes(taxes);

    //    // Agrega el producto a la lista de productos.
    //    items.add(item);

    //    // Agrega la lista de productos a la factura.
    //    invoice.setItems(items);


    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);


    // Crear factura global por valores

    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setTypeCode("I");
    //    invoice.setSeries("F");
    //    invoice.setDate(OptUtil.parseLocalDateTime("2026-02-12T00:00:00"));
    //    invoice.setCurrencyCode("MXN");
    //    invoice.setPaymentFormCode("01");
    //    invoice.setPaymentMethodCode("PUE");
    //    invoice.setExpeditionZipCode("01160");

    //    // Información global
    //    GlobalInformation globalInfo = new GlobalInformation();
    //    globalInfo.setPeriodicityCode("01");
    //    globalInfo.setMonthCode("05");
    //    globalInfo.setYear(2025);
    //    invoice.setGlobalInformation(globalInfo);

    //    // Emisor
    //    InvoiceIssuer emisor = new InvoiceIssuer();
    //    emisor.setLegalName("KARLA FUENTE NOLASCO");
    //    emisor.setTin("FUNK671228PH6");
    //    emisor.setTaxRegimeCode("621");

    //    // Certificados emisor (sellos)
    //    List<TaxCredential> sellos = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0=Certificado (.cer) | 1 Clave privada (.key)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 0=Certificado (.cer) | 1 Clave privada (.key)
    //    key.setPassword(password);

    //    // asignar certificado y clave privada a la lista sellos
    //    sellos.add(cer);
    //    sellos.add(key);

    //    // Asignar sellos del emisor al emisor.
    //    emisor.setTaxCredentials(sellos);

    //    // Asignar el emisor a la factura
    //    invoice.setIssuer(emisor);

    //    // Receptor (Público en general para factura global)
    //    InvoiceRecipient receptor = new InvoiceRecipient();
    //    receptor.setLegalName("PUBLICO EN GENERAL");
    //    receptor.setTin("XAXX010101000");
    //    receptor.setZipCode("01160");
    //    receptor.setTaxRegimeCode("616");
    //    receptor.setCfdiUseCode("S01");
    //    receptor.setEmail("someone@somewhere.com");

    //    invoice.setRecipient(receptor);

    //    // Ventas al publico en general
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();

    //    item.setItemCode("01010101");
    //    item.setQuantity(new BigDecimal("1.0"));
    //    item.setUnitOfMeasurementCode("ACT");
    //    item.setDescription("Venta");
    //    item.setUnitPrice(new BigDecimal("1230.00"));
    //    item.setTaxObjectCode("02");
    //    item.setItemSku("venta0001");
    //    item.setDiscount(new BigDecimal("255.85"));

    //    // impuestos del producto
    //    List<ItemTax> taxes = new ArrayList<>();
    //    ItemTax iva = new ItemTax();
    //    iva.setTaxCode("002"); // IVA
    //    iva.setTaxTypeCode("Tasa"); // Tasa
    //    iva.setTaxRate(new BigDecimal("0.160000")); // 16%
    //    iva.setTaxFlagCode("T"); // T = Traslado | R = Retención

    //    // Agrega iva a los impuestos
    //    taxes.add(iva);

    //    // Agrega la lista de impuestos al producto
    //    item.setItemTaxes(taxes);

    //    // Agrega el producto a la lista de productos
    //    items.add(item);

    //    // Agrega la lista de productos a la factura
    //    invoice.setItems(items);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);



    //    // Crear factura global por referencias

    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setTypeCode("I");
    //    invoice.setSeries("F");
    //    invoice.setDate(currentDate);
    //    invoice.setCurrencyCode("MXN");
    //    invoice.setPaymentFormCode("01");
    //    invoice.setPaymentMethodCode("PUE");
    //    invoice.setExpeditionZipCode("01160");

    //    // Información global
    //    GlobalInformation globalInfo = new GlobalInformation();
    //    globalInfo.setPeriodicityCode("01");
    //    globalInfo.setMonthCode("05");
    //    globalInfo.setYear(2025);
    //    invoice.setGlobalInformation(globalInfo);

    //    // Emisor por referencia
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setId("78d380fd-1b69-4e3c-8bc0-4f57737f7d5f");
    //    invoice.setIssuer(issuer);

    //    // Receptor por referencia
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setId("4e7ba2d7-2302-42f1-9fe4-6b75069f0fc9");
    //    invoice.setRecipient(recipient);

    //    // Ventas al publico en general
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();

    //    item.setItemCode("01010101");
    //    item.setQuantity(new BigDecimal("1.0"));
    //    item.setUnitOfMeasurementCode("ACT");
    //    item.setDescription("Venta");
    //    item.setUnitPrice(new BigDecimal("1230.00"));
    //    item.setTaxObjectCode("02");
    //    item.setItemSku("venta0001");
    //    item.setDiscount(new BigDecimal("255.85"));

    //    // impuestos del producto
    //    List<ItemTax> taxes = new ArrayList<>();
    //    ItemTax iva = new ItemTax();
    //    iva.setTaxCode("002"); // IVA
    //    iva.setTaxTypeCode("Tasa"); // Tasa
    //    iva.setTaxRate(new BigDecimal("0.160000")); // 16%
    //    iva.setTaxFlagCode("T"); // T = Traslado | R = Retención

    //    // Agrega iva a los impuestos
    //    taxes.add(iva);

    //    // Agrega la lista de impuestos al producto
    //    item.setItemTaxes(taxes);

    //    // Agrega el producto a la lista de productos
    //    items.add(item);

    //    // Agrega la lista de productos a la factura
    //    invoice.setItems(items);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);




    //    //*** Generar factura con IVA excento por valores.***//
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setTypeCode("I");
    //    invoice.setSeries("F");
    //    invoice.setDate(currentDate);
    //    invoice.setPaymentFormCode("01");
    //    invoice.setPaymentMethodCode("PUE");
    //    invoice.setExpeditionZipCode("42501");

    //    // Emisor
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setTin("FUNK671228PH6");
    //    issuer.setLegalName("KARLA FUENTE NOLASCO");
    //    issuer.setTaxRegimeCode("621");

    //    // Certificados del emisor
    //    List<TaxCredential> credentials = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0 = Certificado (.cer)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 1 = Clave privada (.key)
    //    key.setPassword(password);

    //    credentials.add(cer);
    //    credentials.add(key);

    //    issuer.setTaxCredentials(credentials);
    //    invoice.setIssuer(issuer);

    //    // Receptor
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setTin("EKU9003173C9");
    //    recipient.setLegalName("ESCUELA KEMPER URGATE");
    //    recipient.setZipCode("42501");
    //    recipient.setTaxRegimeCode("601");
    //    recipient.setCfdiUseCode("G01");
    //    recipient.setEmail("someone@somewhere.com");
    //    invoice.setRecipient(recipient);

    //    // Productos / Servicios
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setItemCode("01010101");
    //    item.setQuantity(new BigDecimal("9.5"));
    //    item.setUnitOfMeasurementCode("E48");
    //    item.setDescription("Invoicing software as a service");
    //    item.setUnitPrice(new BigDecimal("3587.75"));
    //    item.setTaxObjectCode("02");
    //    item.setItemSku("7506022301697");
    //    item.setDiscount(new BigDecimal("255.85"));

    //    // Impuestos del producto (IVA exento)
    //    List<ItemTax> taxes = new ArrayList<>();
    //    ItemTax tax = new ItemTax();
    //    tax.setTaxCode("002");
    //    tax.setTaxTypeCode("Exento");
    //    tax.setTaxFlagCode("T"); // T = Traslado | R = Retención
    //    taxes.add(tax);
    //    item.setItemTaxes(taxes);

    //    items.add(item);
    //    invoice.setItems(items);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);


    //    // Generar factura IVA tasa cero
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setTypeCode("I");
    //    invoice.setSeries("F");
    //    invoice.setDate(currentDate);
    //    invoice.setPaymentFormCode("01");
    //    invoice.setPaymentMethodCode("PUE");
    //    invoice.setExpeditionZipCode("42501");

    //    // Emisor
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setTin("FUNK671228PH6");
    //    issuer.setLegalName("KARLA FUENTE NOLASCO");
    //    issuer.setTaxRegimeCode("621");

    //    // Certificados del emisor
    //    List<TaxCredential> credentials = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0 = Certificado (.cer)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 1 = Clave privada (.key)
    //    key.setPassword(password);

    //    credentials.add(cer);
    //    credentials.add(key);

    //    issuer.setTaxCredentials(credentials);
    //    invoice.setIssuer(issuer);

    //    // Receptor
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setTin("EKU9003173C9");
    //    recipient.setLegalName("ESCUELA KEMPER URGATE");
    //    recipient.setZipCode("42501");
    //    recipient.setTaxRegimeCode("601");
    //    recipient.setCfdiUseCode("G01");
    //    recipient.setEmail("someone@somewhere.com");
    //    invoice.setRecipient(recipient);

    //    // Productos / Servicios
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setItemCode("01010101");
    //    item.setQuantity(new BigDecimal("9.5"));
    //    item.setUnitOfMeasurementCode("E48");
    //    item.setDescription("Invoicing software as a service");
    //    item.setUnitPrice(new BigDecimal("3587.75"));
    //    item.setTaxObjectCode("02");
    //    item.setItemSku("7506022301697");
    //    item.setDiscount(new BigDecimal("255.85"));

    //    // Impuestos del producto (IVA tasa cero)
    //    List<ItemTax> taxes = new ArrayList<>();
    //    ItemTax tax = new ItemTax();
    //    tax.setTaxCode("002");
    //    tax.setTaxTypeCode("Tasa");
    //    tax.setTaxRate(new BigDecimal("0.000000"));
    //    tax.setTaxFlagCode("T"); // T = Traslado | R = Retención
    //    taxes.add(tax);
    //    item.setItemTaxes(taxes);

    //    items.add(item);
    //    invoice.setItems(items);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);



    //    // Generar factura por referencias
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("F");
    //    invoice.setDate(currentDate);
    //    invoice.setPaymentFormCode("01");
    //    invoice.setCurrencyCode("MXN");
    //    invoice.setTypeCode("I");
    //    invoice.setExpeditionZipCode("42501");
    //    invoice.setPaymentMethodCode("PUE");

    //    // Emisor por referencia
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
    //    invoice.setIssuer(issuer);

    //    // Receptor por referencia
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
    //    invoice.setRecipient(recipient);

    //    // Producto / Servicio por referencia
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setId("114a4be5-fb65-40b2-a762-ff0c55c6ebfa");
    //    item.setQuantity(new BigDecimal("2.0"));
    //    item.setDiscount(new BigDecimal("255.85"));
    //    items.add(item);
    //    invoice.setItems(items);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);


    //     // Generar factura con precios dinámicos
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("F");
    //    invoice.setDate(currentDate);
    //    invoice.setPaymentFormCode("01");
    //    invoice.setCurrencyCode("MXN");
    //    invoice.setTypeCode("I");
    //    invoice.setExpeditionZipCode("42501");
    //    invoice.setPaymentMethodCode("PUE");

    //    // Emisor por referencia
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
    //    invoice.setIssuer(issuer);

    //    // Receptor por referencia
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
    //    invoice.setRecipient(recipient);

    //    // Producto / Servicio por referencia
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setId("114a4be5-fb65-40b2-a762-ff0c55c6ebfa");
    //    item.setQuantity(new BigDecimal("1.0"));
    //    item.setUnitPrice(new BigDecimal("200.00"));
    //    items.add(item);
    //    invoice.setItems(items);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);



    //    // Generar nota de crédito por valores
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("CN");
    //    invoice.setDate(currentDate);
    //    invoice.setPaymentFormCode("03");
    //    invoice.setCurrencyCode("MXN");
    //    invoice.setTypeCode("E");
    //    invoice.setExpeditionZipCode("01160");
    //    invoice.setPaymentMethodCode("PUE");


    //    // Emisor
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setTin("FUNK671228PH6");
    //    issuer.setLegalName("KARLA FUENTE NOLASCO");
    //    issuer.setTaxRegimeCode("621");

    //    // Certificados del emisor
    //    List<TaxCredential> credentials = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0 = Certificado (.cer)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 1 = Clave privada (.key)
    //    key.setPassword(password);

    //    credentials.add(cer);
    //    credentials.add(key);

    //    issuer.setTaxCredentials(credentials);
    //    invoice.setIssuer(issuer);

    //    // Receptor
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setTin("EKU9003173C9");
    //    recipient.setLegalName("ESCUELA KEMPER URGATE");
    //    recipient.setZipCode("42501");
    //    recipient.setTaxRegimeCode("601");
    //    recipient.setCfdiUseCode("G01");
    //    recipient.setEmail("someone@somewhere.com");
    //    invoice.setRecipient(recipient);

    //    // Facturas relacionadas
    //    List<RelatedInvoice> relatedInvoices = new ArrayList<>();
    //    RelatedInvoice related = new RelatedInvoice();
    //    related.setUuid("5FB2822E-396D-4725-8521-CDC4BDD20CCF");
    //    related.setRelationshipTypeCode("01");
    //    relatedInvoices.add(related);
    //    invoice.setRelatedInvoices(relatedInvoices);

    //    // Productos / Servicios
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setItemCode("01010101");
    //    item.setQuantity(new BigDecimal("0.5"));
    //    item.setUnitOfMeasurementCode("E48");
    //    item.setDescription("Invoicing software as a service");
    //    item.setUnitPrice(new BigDecimal("3587.75"));
    //    item.setTaxObjectCode("02");
    //    item.setItemSku("7506022301697");

    //    // Impuestos del producto
    //    List<ItemTax> taxes = new ArrayList<>();
    //    ItemTax tax = new ItemTax();
    //    tax.setTaxCode("002");
    //    tax.setTaxTypeCode("Tasa");
    //    tax.setTaxRate(new BigDecimal("0.160000"));
    //    tax.setTaxFlagCode("T"); // T = Traslado | R = Retención
    //    taxes.add(tax);
    //    item.setItemTaxes(taxes);

    //    items.add(item);
    //    invoice.setItems(items);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);


    //    // Generar nota de credito por referencias
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("CN");
    //    invoice.setDate(currentDate);
    //    invoice.setPaymentFormCode("03");
    //    invoice.setCurrencyCode("MXN");
    //    invoice.setTypeCode("E");
    //    invoice.setExpeditionZipCode("01160");
    //    invoice.setPaymentMethodCode("PUE");

    //    // Emisor por referencia
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
    //    invoice.setIssuer(issuer);

    //    // Receptor por referencia
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
    //    invoice.setRecipient(recipient);

    //    // Facturas relacionadas
    //    List<RelatedInvoice> relatedInvoices = new ArrayList<>();
    //    RelatedInvoice related = new RelatedInvoice();
    //    related.setUuid("5FB2822E-396D-4725-8521-CDC4BDD20CCF");
    //    related.setRelationshipTypeCode("01");
    //    relatedInvoices.add(related);
    //    invoice.setRelatedInvoices(relatedInvoices);

    //    // Productos / Servicios por referencia
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setId("114a4be5-fb65-40b2-a762-ff0c55c6ebfa");
    //    item.setQuantity(new BigDecimal("0.5"));
    //    items.add(item);
    //    invoice.setItems(items);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);

    //     // Generar nota de crédito con precios dinámicos
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("CN");
    //    invoice.setDate(currentDate);
    //    invoice.setPaymentFormCode("03");
    //    invoice.setCurrencyCode("MXN");
    //    invoice.setTypeCode("E");
    //    invoice.setExpeditionZipCode("01160");
    //    invoice.setPaymentMethodCode("PUE");

    //    // Emisor por referencia
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
    //    invoice.setIssuer(issuer);

    //    // Receptor por referencia
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
    //    invoice.setRecipient(recipient);

    //    // Facturas relacionadas
    //    List<RelatedInvoice> relatedInvoices = new ArrayList<>();
    //    RelatedInvoice related = new RelatedInvoice();
    //    related.setUuid("5FB2822E-396D-4725-8521-CDC4BDD20CCF");
    //    related.setRelationshipTypeCode("01");
    //    relatedInvoices.add(related);
    //    invoice.setRelatedInvoices(relatedInvoices);

    //    // Productos / Servicios por referencia
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setId("114a4be5-fb65-40b2-a762-ff0c55c6ebfa");
    //    item.setQuantity(new BigDecimal("0.5"));
    //    item.setUnitPrice(new BigDecimal("150.0"));
    //    items.add(item);
    //    invoice.setItems(items);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);


    //    // Genera complemento de pago por valores
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("CP");
    //    invoice.setDate(currentDate);
    //    invoice.setCurrencyCode("XXX");
    //    invoice.setTypeCode("P");
    //    invoice.setExpeditionZipCode("01160");

    //    // Emisor
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setTin("FUNK671228PH6");
    //    issuer.setLegalName("KARLA FUENTE NOLASCO");
    //    issuer.setTaxRegimeCode("621");

    //    // Certificados del emisor
    //    List<TaxCredential> credentials = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0 = Certificado (.cer)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 1 = Clave privada (.key)
    //    key.setPassword(password);

    //    credentials.add(cer);
    //    credentials.add(key);

    //    issuer.setTaxCredentials(credentials);
    //    invoice.setIssuer(issuer);

    //    // Receptor
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setTin("EKU9003173C9");
    //    recipient.setLegalName("ESCUELA KEMPER URGATE");
    //    recipient.setZipCode("42501");
    //    recipient.setTaxRegimeCode("601");
    //    recipient.setCfdiUseCode("CP01");
    //    recipient.setEmail("someone@somewhere.com");
    //    invoice.setRecipient(recipient);

    //    // Ítem (Complemento de pago, se utiliza un ítem para reflejar el pago)
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setItemCode("84111506");
    //    item.setQuantity(new BigDecimal("1.0"));
    //    item.setUnitOfMeasurementCode("ACT");
    //    item.setDescription("Pago");
    //    item.setUnitPrice(new BigDecimal("0.0"));
    //    item.setTaxObjectCode("01");
    //    items.add(item);
    //    invoice.setItems(items);

    //    // Pagos
    //    InvoicePayment payment = new InvoicePayment();
    //    payment.setPaymentDate(OptUtil.parseLocalDateTime("2026-02-09"));
    //    payment.setPaymentFormCode("28");
    //    payment.setCurrencyCode("MXN");
    //    payment.setAmount(new BigDecimal("11600.00"));
    //    payment.setSourceBankTin("BSM970519DU8");
    //    payment.setSourceBankAccount("1234567891012131");
    //    payment.setTargetBankTin("BBA830831LJ2");
    //    payment.setTargetBankAccount("1234567890");

    //    // Facturas pagadas en este pago
    //    List<PaidInvoice> paidInvoices = new ArrayList<>();
    //    PaidInvoice paidInvoice = new PaidInvoice();
    //    paidInvoice.setUuid("5C7B0622-01B4-4EB8-96D0-E0DEBD89FF0F");
    //    paidInvoice.setSeries("F");
    //    paidInvoice.setNumber("1501");
    //    paidInvoice.setCurrencyCode("MXN");
    //    paidInvoice.setPartialityNumber(1);
    //    paidInvoice.setSubTotal(new BigDecimal("10000.0"));
    //    paidInvoice.setPreviousBalance(new BigDecimal("11600.00"));
    //    paidInvoice.setPaymentAmount(new BigDecimal("11600.00"));
    //    paidInvoice.setRemainingBalance(new BigDecimal("0.0"));
    //    paidInvoice.setTaxObjectCode("02");

    //    // Impuestos de la factura pagada
    //    List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();
    //    PaidInvoiceTax paidTax = new PaidInvoiceTax();
    //    paidTax.setTaxCode("002");
    //    paidTax.setTaxTypeCode("Tasa");
    //    paidTax.setTaxRate(new BigDecimal("0.160000"));
    //    paidTax.setTaxFlagCode("T"); // T = Traslado | R = Retención
    //    paidInvoiceTaxes.add(paidTax);

    //    paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
    //    paidInvoices.add(paidInvoice);
    //    payment.setPaidInvoices(paidInvoices);

    //    Complement complement = new Complement();
    //    complement.setPayment(payment);
    //    invoice.setComplement(complement);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);


    //    // Generar complemento de pago por referencias
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("CP");
    //    invoice.setDate(currentDate);
    //    invoice.setCurrencyCode("XXX");
    //    invoice.setTypeCode("P");
    //    invoice.setExpeditionZipCode("01160");


    //    // Emisor por referencia
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
    //    invoice.setIssuer(issuer);

    //    // Receptor por referencia
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
    //    invoice.setRecipient(recipient);

    //    // Pagos
    //    List<InvoicePayment> payments = new ArrayList<>();
    //    InvoicePayment payment = new InvoicePayment();
    //    payment.setPaymentDate(OptUtil.parseLocalDateTime("2024-06-03T14:44:56"));
    //    payment.setPaymentFormCode("28");
    //    payment.setCurrencyCode("MXN");
    //    payment.setAmount(new BigDecimal("11600.00"));
    //    payment.setSourceBankTin("BSM970519DU8");
    //    payment.setSourceBankAccount("1234567891012131");
    //    payment.setTargetBankTin("BBA830831LJ2");
    //    payment.setTargetBankAccount("1234567890");

    //    // Facturas pagadas en este pago
    //    List<PaidInvoice> paidInvoices = new ArrayList<>();
    //    PaidInvoice paidInvoice = new PaidInvoice();
    //    paidInvoice.setUuid("5C7B0622-01B4-4EB8-96D0-E0DEBD89FF0F");
    //    paidInvoice.setSeries("F");
    //    paidInvoice.setNumber("1501");
    //    paidInvoice.setCurrencyCode("MXN");
    //    paidInvoice.setPartialityNumber(1);
    //    paidInvoice.setSubTotal(new BigDecimal("10000.0"));
    //    paidInvoice.setPreviousBalance(new BigDecimal("11600.00"));
    //    paidInvoice.setPaymentAmount(new BigDecimal("11600.00"));
    //    paidInvoice.setRemainingBalance(new BigDecimal("0.0"));
    //    paidInvoice.setTaxObjectCode("02");

    //    // Impuestos de la factura pagada
    //    List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();
    //    PaidInvoiceTax paidTax = new PaidInvoiceTax();
    //    paidTax.setTaxCode("002");
    //    paidTax.setTaxTypeCode("Tasa");
    //    paidTax.setTaxRate(new BigDecimal("0.160000"));
    //    paidTax.setTaxFlagCode("T");
    //    paidInvoiceTaxes.add(paidTax);

    //    paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
    //    paidInvoices.add(paidInvoice);
    //    payment.setPaidInvoices(paidInvoices);

    //    Complement complement = new Complement();
    //    complement.setPayment(payment);
    //    invoice.setComplement(complement);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);


    //    // Genera complemento de pago, factura en MXN y el pago en USD
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("usd-mxn");
    //    invoice.setDate(currentDate);
    //    invoice.setCurrencyCode("XXX");
    //    invoice.setTypeCode("P");
    //    invoice.setExpeditionZipCode("01160");

    //    // Emisor
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setTin("FUNK671228PH6");
    //    issuer.setLegalName("KARLA FUENTE NOLASCO");
    //    issuer.setTaxRegimeCode("621");

    //    // Certificados del emisor
    //    List<TaxCredential> credentials = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0 = Certificado (.cer)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 1 = Clave privada (.key)
    //    key.setPassword(password);

    //    credentials.add(cer);
    //    credentials.add(key);

    //    issuer.setTaxCredentials(credentials);
    //    invoice.setIssuer(issuer);

    //    // Receptor
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setTin("EKU9003173C9");
    //    recipient.setLegalName("ESCUELA KEMPER URGATE");
    //    recipient.setZipCode("42501");
    //    recipient.setTaxRegimeCode("601");
    //    recipient.setCfdiUseCode("CP01");
    //    recipient.setEmail("someone@somewhere.com");
    //    invoice.setRecipient(recipient);

    //    // Ítem (Complemento de pago)
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setItemCode("84111506");
    //    item.setQuantity(new BigDecimal("1.0"));
    //    item.setUnitOfMeasurementCode("ACT");
    //    item.setDescription("Pago");
    //    item.setUnitPrice(new BigDecimal("0.0"));
    //    item.setTaxObjectCode("01");
    //    items.add(item);
    //    invoice.setItems(items);

    //    // Pagos
    //    List<InvoicePayment> payments = new ArrayList<>();
    //    InvoicePayment payment = new InvoicePayment();
    //    payment.setPaymentDate(OptUtil.parseLocalDateTime("2024-06-03T14:44:56"));
    //    payment.setPaymentFormCode("28");
    //    payment.setCurrencyCode("USD");
    //    payment.setExchangeRate(new BigDecimal("20.64"));
    //    payment.setAmount(new BigDecimal("5.62"));
    //    payment.setSourceBankTin("BSM970519DU8");
    //    payment.setSourceBankAccount("1234567891012131");
    //    payment.setTargetBankTin("BBA830831LJ2");
    //    payment.setTargetBankAccount("1234567890");

    //    // Facturas pagadas en este pago
    //    List<PaidInvoice> paidInvoices = new ArrayList<>();
    //    PaidInvoice paidInvoice = new PaidInvoice();
    //    paidInvoice.setUuid("4a5d025b-813a-4acf-9f32-8fb61f4918ac");
    //    paidInvoice.setSeries("F");
    //    paidInvoice.setNumber("2");
    //    paidInvoice.setCurrencyCode("MXN");
    //    paidInvoice.setEquivalence(new BigDecimal("20.64"));
    //    paidInvoice.setPartialityNumber(1);
    //    paidInvoice.setSubTotal(new BigDecimal("100.00"));
    //    paidInvoice.setPreviousBalance(new BigDecimal("116.00"));
    //    paidInvoice.setPaymentAmount(new BigDecimal("116.00"));
    //    paidInvoice.setRemainingBalance(new BigDecimal("0.0"));
    //    paidInvoice.setTaxObjectCode("02");

    //    // Impuestos de la factura pagada
    //    List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();

    //    PaidInvoiceTax tax1 = new PaidInvoiceTax();
    //    tax1.setTaxCode("002");
    //    tax1.setTaxTypeCode("Tasa");
    //    tax1.setTaxRate(new BigDecimal("0.160000"));
    //    tax1.setTaxFlagCode("T");
    //    paidInvoiceTaxes.add(tax1);

    //    PaidInvoiceTax tax2 = new PaidInvoiceTax();
    //    tax2.setTaxCode("002");
    //    tax2.setTaxTypeCode("Tasa");
    //    tax2.setTaxRate(new BigDecimal("0.106667"));
    //    tax2.setTaxFlagCode("R");
    //    paidInvoiceTaxes.add(tax2);

    //    PaidInvoiceTax tax3 = new PaidInvoiceTax();
    //    tax3.setTaxCode("001");
    //    tax3.setTaxTypeCode("Tasa");
    //    tax3.setTaxRate(new BigDecimal("0.100000"));
    //    tax3.setTaxFlagCode("R");
    //    paidInvoiceTaxes.add(tax3);

    //    paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
    //    paidInvoices.add(paidInvoice);

    //    Complement complement = new Complement();
    //    complement.setPayment(payment);

    //    invoice.setComplement(complement);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);



    //    // Genera complemento de pago, factura en USD y el pago en MXN
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("MXN-USD");
    //    invoice.setDate(currentDate);
    //    invoice.setCurrencyCode("XXX");
    //    invoice.setTypeCode("P");
    //    invoice.setExpeditionZipCode("01160");

    //    // Emisor
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setTin("FUNK671228PH6");
    //    issuer.setLegalName("KARLA FUENTE NOLASCO");
    //    issuer.setTaxRegimeCode("621");

    //    // Certificados del emisor
    //    List<TaxCredential> credentials = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0 = Certificado (.cer)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 1 = Clave privada (.key)
    //    key.setPassword(password);

    //    credentials.add(cer);
    //    credentials.add(key);

    //    issuer.setTaxCredentials(credentials);
    //    invoice.setIssuer(issuer);

    //    // Receptor
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setTin("EKU9003173C9");
    //    recipient.setLegalName("ESCUELA KEMPER URGATE");
    //    recipient.setZipCode("42501");
    //    recipient.setTaxRegimeCode("601");
    //    recipient.setCfdiUseCode("CP01");
    //    recipient.setEmail("someone@somewhere.com");
    //    invoice.setRecipient(recipient);

    //    // Ítem (Complemento de pago)
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setItemCode("84111506");
    //    item.setQuantity(new BigDecimal("1.0"));
    //    item.setUnitOfMeasurementCode("ACT");
    //    item.setDescription("Pago");
    //    item.setUnitPrice(new BigDecimal("0.0"));
    //    item.setTaxObjectCode("01");
    //    items.add(item);
    //    invoice.setItems(items);

    //    // Pagos
    //    List<InvoicePayment> payments = new ArrayList<>();
    //    InvoicePayment payment = new InvoicePayment();
    //    payment.setPaymentDate(OptUtil.parseLocalDateTime("2024-06-03T14:44:56"));
    //    payment.setPaymentFormCode("28");
    //    payment.setCurrencyCode("MXN");
    //    payment.setAmount(new BigDecimal("921.23"));
    //    payment.setSourceBankTin("BSM970519DU8");
    //    payment.setSourceBankAccount("1234567891012131");
    //    payment.setTargetBankTin("BBA830831LJ2");
    //    payment.setTargetBankAccount("1234567890");

    //    // Facturas pagadas en este pago
    //    List<PaidInvoice> paidInvoices = new ArrayList<>();
    //    PaidInvoice paidInvoice = new PaidInvoice();
    //    paidInvoice.setUuid("4a5d025b-813a-4acf-9f32-8fb61f4918ac");
    //    paidInvoice.setSeries("F");
    //    paidInvoice.setNumber("2");
    //    paidInvoice.setCurrencyCode("USD");
    //    paidInvoice.setEquivalence(new BigDecimal("0.045331"));
    //    paidInvoice.setPartialityNumber(1);
    //    paidInvoice.setSubTotal(new BigDecimal("36.000"));
    //    paidInvoice.setPreviousBalance(new BigDecimal("41.76"));
    //    paidInvoice.setPaymentAmount(new BigDecimal("41.76"));
    //    paidInvoice.setRemainingBalance(new BigDecimal("0.0"));
    //    paidInvoice.setTaxObjectCode("02");

    //    // Impuestos de la factura pagada
    //    List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();

    //    PaidInvoiceTax tax1 = new PaidInvoiceTax();
    //    tax1.setTaxCode("002");
    //    tax1.setTaxTypeCode("Tasa");
    //    tax1.setTaxRate(new BigDecimal("0.160000"));
    //    tax1.setTaxFlagCode("T");
    //    paidInvoiceTaxes.add(tax1);

    //    PaidInvoiceTax tax2 = new PaidInvoiceTax();
    //    tax2.setTaxCode("002");
    //    tax2.setTaxTypeCode("Tasa");
    //    tax2.setTaxRate(new BigDecimal("0.106667"));
    //    tax2.setTaxFlagCode("R");
    //    paidInvoiceTaxes.add(tax2);

    //    PaidInvoiceTax tax3 = new PaidInvoiceTax();
    //    tax3.setTaxCode("001");
    //    tax3.setTaxTypeCode("Tasa");
    //    tax3.setTaxRate(new BigDecimal("0.100000"));
    //    tax3.setTaxFlagCode("R");
    //    paidInvoiceTaxes.add(tax3);

    //    paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
    //    paidInvoices.add(paidInvoice);
    //    Complement complement = new Complement();
    //    complement.setPayment(payment);

    //    invoice.setComplement(complement);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);



    //     // Genera complemento de pago, factura en USD y el pago en EUR
    //    Invoice invoice = new Invoice();
    //    invoice.setVersionCode("4.0");
    //    invoice.setSeries("MXN-USD");
    //    invoice.setDate(currentDate);
    //    invoice.setCurrencyCode("XXX");
    //    invoice.setTypeCode("P");
    //    invoice.setExpeditionZipCode("01160");


    //    // Emisor
    //    InvoiceIssuer issuer = new InvoiceIssuer();
    //    issuer.setTin("FUNK671228PH6");
    //    issuer.setLegalName("KARLA FUENTE NOLASCO");
    //    issuer.setTaxRegimeCode("621");

    //    // Certificados del emisor
    //    List<TaxCredential> credentials = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0 = Certificado (.cer)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 1 = Clave privada (.key)
    //    key.setPassword(password);

    //    credentials.add(cer);
    //    credentials.add(key);

    //    issuer.setTaxCredentials(credentials);
    //    invoice.setIssuer(issuer);

    //    // Receptor
    //    InvoiceRecipient recipient = new InvoiceRecipient();
    //    recipient.setTin("EKU9003173C9");
    //    recipient.setLegalName("ESCUELA KEMPER URGATE");
    //    recipient.setZipCode("42501");
    //    recipient.setTaxRegimeCode("601");
    //    recipient.setCfdiUseCode("CP01");
    //    recipient.setEmail("someone@somewhere.com");
    //    invoice.setRecipient(recipient);

    //    // Ítem (Complemento de pago)
    //    List<InvoiceItem> items = new ArrayList<>();
    //    InvoiceItem item = new InvoiceItem();
    //    item.setItemCode("84111506");
    //    item.setQuantity(new BigDecimal("1.0"));
    //    item.setUnitOfMeasurementCode("ACT");
    //    item.setDescription("Pago");
    //    item.setUnitPrice(new BigDecimal("0.0"));
    //    item.setTaxObjectCode("01");
    //    items.add(item);
    //    invoice.setItems(items);

    //    // Pagos
    //    List<InvoicePayment> payments = new ArrayList<>();
    //    InvoicePayment payment = new InvoicePayment();
    //    payment.setPaymentDate(OptUtil.parseLocalDateTime("2024-06-03T14:44:56"));
    //    payment.setPaymentFormCode("28");
    //    payment.setCurrencyCode("EUR");
    //    payment.setExchangeRate(new BigDecimal("25.00"));
    //    payment.setAmount(new BigDecimal("100.00"));
    //    payment.setSourceBankTin("BSM970519DU8");
    //    payment.setSourceBankAccount("1234567891012131");
    //    payment.setTargetBankTin("BBA830831LJ2");
    //    payment.setTargetBankAccount("1234567890");

    //    // Facturas pagadas en este pago
    //    List<PaidInvoice> paidInvoices = new ArrayList<>();
    //    PaidInvoice paidInvoice = new PaidInvoice();
    //    paidInvoice.setUuid("4a5d025b-813a-4acf-9f32-8fb61f4918ac");
    //    paidInvoice.setSeries("F");
    //    paidInvoice.setNumber("2");
    //    paidInvoice.setCurrencyCode("USD");
    //    paidInvoice.setEquivalence(new BigDecimal("1.160"));
    //    paidInvoice.setPartialityNumber(1);
    //    paidInvoice.setSubTotal(new BigDecimal("100.0"));
    //    paidInvoice.setPreviousBalance(new BigDecimal("116.00"));
    //    paidInvoice.setPaymentAmount(new BigDecimal("116.00"));
    //    paidInvoice.setRemainingBalance(new BigDecimal("0.0"));
    //    paidInvoice.setTaxObjectCode("02");

    //    // Impuestos de la factura pagada
    //    List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();

    //    PaidInvoiceTax tax1 = new PaidInvoiceTax();
    //    tax1.setTaxCode("002");
    //    tax1.setTaxTypeCode("Tasa");
    //    tax1.setTaxRate(new BigDecimal("0.160000"));
    //    tax1.setTaxFlagCode("T");
    //    paidInvoiceTaxes.add(tax1);

    //    PaidInvoiceTax tax2 = new PaidInvoiceTax();
    //    tax2.setTaxCode("002");
    //    tax2.setTaxTypeCode("Tasa");
    //    tax2.setTaxRate(new BigDecimal("0.106667"));
    //    tax2.setTaxFlagCode("R");
    //    paidInvoiceTaxes.add(tax2);

    //    PaidInvoiceTax tax3 = new PaidInvoiceTax();
    //    tax3.setTaxCode("001");
    //    tax3.setTaxTypeCode("Tasa");
    //    tax3.setTaxRate(new BigDecimal("0.100000"));
    //    tax3.setTaxFlagCode("R");
    //    paidInvoiceTaxes.add(tax3);

    //    paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
    //    paidInvoices.add(paidInvoice);
    //    payment.setPaidInvoices(paidInvoices);
    //    Complement complement = new Complement();
    //    complement.setPayment(payment);

    //    invoice.setComplement(complement);

    //    ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
    //    System.out.println(apiResponse);


    //    // Cancelación de factura por valores. Vea https://docs.fiscalapi.com/catalogs-info#catalogo-de-motivos-de-cancelacion-de-cfdi
    //    InvoiceCancellationRequest request = new InvoiceCancellationRequest();
    //    request.setInvoiceUuid("ca0758bf-16f6-43c4-b317-8b51fa201d7c");
    //    request.setTin("FUNK671228PH6");
    //    request.setCancellationReasonCode("01");
    //    request.setReplacementUuid("de841944-bd4f-4bb8-adfe-2a2282787c62");

    //    List<TaxCredential> credentials = new ArrayList<>();

    //    TaxCredential cer = new TaxCredential();
    //    cer.setBase64File(base64Cer);
    //    cer.setFileType(0); // 0 = Certificado (.cer)
    //    cer.setPassword(password);

    //    TaxCredential key = new TaxCredential();
    //    key.setBase64File(base64Key);
    //    key.setFileType(1); // 1 = Clave privada (.key)
    //    key.setPassword(password);

    //    credentials.add(cer);
    //    credentials.add(key);

    //    request.setTaxCredentials(credentials);

    //    ApiResponse<InvoiceCancellationResponse> apiResponse = client.getInvoiceService().cancel(request);
    //    System.out.println(apiResponse);


    //    // Cancelación de facturas por valores. Vea https://docs.fiscalapi.com/catalogs-info#catalogo-de-motivos-de-cancelacion-de-cfdi
    //    InvoiceCancellationRequest request = new InvoiceCancellationRequest();
    //    request.setId("29abb222-5a15-4f6c-876e-cf27be104886");
    //    request.setCancellationReasonCode("02");
    //    //request.setReplacementUuid("de841944-bd4f-4bb8-adfe-2a2282787c62"); //Obligatorio cuando el motivo de cancelación es 01

    //    ApiResponse<InvoiceCancellationResponse> apiResponse = client.getInvoiceService().cancel(request);
    //    System.out.println(apiResponse);


    //    // Consultar situación (status) de una factura por valores
    //    InvoiceStatusRequest request = new InvoiceStatusRequest();
    //    request.setIssuerTin("POPJ450924HD6");
    //    request.setRecipientTin("MEJJ940824C61");
    //    request.setInvoiceTotal(new BigDecimal("430.00"));
    //    request.setInvoiceUuid("8e0fdc23-e148-4cf5-b3ce-4459f31c9c45");
    //    request.setLast8DigitsIssuerSignature("oxPKRg==");

    //    ApiResponse<InvoiceStatusResponse> apiResponse = client.getInvoiceService().status(request);
    //    System.out.println(apiResponse);



    //    // Consultar situación (status) de una factura por referencias
    //    InvoiceStatusRequest request = new InvoiceStatusRequest();
    //    request.setId("b984ce17-05c0-431c-98de-7e28a378d909");

    //    ApiResponse<InvoiceStatusResponse> apiResponse = client.getInvoiceService().status(request);
    //    System.out.println(apiResponse);


    //    // Genera PDF de una factura por valores
    //    PdfRequest request = new PdfRequest();
    //    request.setInvoiceId("96d93ff4-95c6-4381-858a-6551259d17ad");
    //    request.setBandColor("#FFA500");
    //    request.setFontColor("#FFFFFF");
    //    request.setBase64Logo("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");

    //    ApiResponse<PdfResponse> apiResponse = client.getInvoiceService().getPdf(request);
    //    System.out.println(apiResponse);


    //    // Genera PDF de una factura por referencias.
    //    PdfRequest request = new PdfRequest();
    //    request.setInvoiceId("96d93ff4-95c6-4381-858a-6551259d17ad");
    //    ApiResponse<PdfResponse> apiResponse = client.getInvoiceService().getPdf(request);
    //    System.out.println(apiResponse);



    //    // Enviar factura al correo por valores
    //    InvoiceEmailRequest request = new InvoiceEmailRequest();
    //    request.setInvoiceId("96d93ff4-95c6-4381-858a-6551259d17ad");
    //    request.setBandColor("#FFA500");
    //    request.setFontColor("#FFFFFF");
    //    request.setToEmail("email@domain.com");
    //    request.setBase64Logo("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");

    //    ApiResponse<Boolean> apiResponse = client.getInvoiceService().send(request);
    //    System.out.println(apiResponse);


    //    // Enviar factura al correo por referencias
    //    InvoiceEmailRequest request = new InvoiceEmailRequest("96d93ff4-95c6-4381-858a-6551259d17ad", "soporte@fiscalapi.com");

    //    ApiResponse<Boolean> apiResponse = client.getInvoiceService().send(request);
    //    System.out.println(apiResponse);


    //    // Recuperar XML de una factura por id.
    //    ApiResponse<XmlResponse> response = client.getInvoiceService().getXml("b984ce17-05c0-431c-98de-7e28a378d909");
    //    System.out.println(response);
    // //endregion

//        // ***Obtener una factura por Id***//
        //ApiResponse<Invoice> apiResponse = client.getInvoiceService().getById("1207c05b-9c4b-42ed-aa39-1fab4e993c7b",true);
        //System.out.printf("apiResponse: %s\n", apiResponse);

//        // ***Listar facturas***//
//        ApiResponse<PagedList<Invoice>> apiResponse = client.getInvoiceService().getList(1,3);
//        System.out.printf("apiResponse: %s\n", apiResponse);



        // Sellos de KARLA FUENTE NOLASCO. Ver https://docs.fiscalapi.com/tax-files-info#codificacion-de-fiel-o-csd-en-base64
        final String base64Cer = "MIIFgDCCA2igAwIBAgIUMzAwMDEwMDAwMDA1MDAwMDM0NDYwDQYJKoZIhvcNAQELBQAwggErMQ8wDQYDVQQDDAZBQyBVQVQxLjAsBgNVBAoMJVNFUlZJQ0lPIERFIEFETUlOSVNUUkFDSU9OIFRSSUJVVEFSSUExGjAYBgNVBAsMEVNBVC1JRVMgQXV0aG9yaXR5MSgwJgYJKoZIhvcNAQkBFhlvc2Nhci5tYXJ0aW5lekBzYXQuZ29iLm14MR0wGwYDVQQJDBQzcmEgY2VycmFkYSBkZSBjYWxpejEOMAwGA1UEEQwFMDYzNzAxCzAJBgNVBAYTAk1YMRkwFwYDVQQIDBBDSVVEQUQgREUgTUVYSUNPMREwDwYDVQQHDAhDT1lPQUNBTjERMA8GA1UELRMIMi41LjQuNDUxJTAjBgkqhkiG9w0BCQITFnJlc3BvbnNhYmxlOiBBQ0RNQS1TQVQwHhcNMjMwNTE4MTQzNTM3WhcNMjcwNTE4MTQzNTM3WjCBpzEdMBsGA1UEAxMUS0FSTEEgRlVFTlRFIE5PTEFTQ08xHTAbBgNVBCkTFEtBUkxBIEZVRU5URSBOT0xBU0NPMR0wGwYDVQQKExRLQVJMQSBGVUVOVEUgTk9MQVNDTzEWMBQGA1UELRMNRlVOSzY3MTIyOFBINjEbMBkGA1UEBRMSRlVOSzY3MTIyOE1DTE5MUjA1MRMwEQYDVQQLEwpTdWN1cnNhbCAxMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAhNXbTSqGX6+/3Urpemyy5vVG2IdP2v7v001+c4BoMxEDFDQ32cOFdDiRxy0Fq9aR+Ojrofq8VeftvN586iyA1A6a0QnA68i7JnQKI4uJy+u0qiixuHu6u3b3BhSpoaVHcUtqFWLLlzr0yBxfVLOqVna/1/tHbQJg9hx57mp97P0JmXO1WeIqi+Zqob/mVZh2lsPGdJ8iqgjYFaFn9QVOQ1Pq74o1PTqwfzqgJSfV0zOOlESDPWggaDAYE4VNyTBisOUjlNd0x7ppcTxSi3yenrJHqkq/pqJsRLKf6VJ/s9p6bsd2bj07hSDpjlDC2lB25eEfkEkeMkXoE7ErXQ5QCwIDAQABox0wGzAMBgNVHRMBAf8EAjAAMAsGA1UdDwQEAwIGwDANBgkqhkiG9w0BAQsFAAOCAgEAHwYpgbClHULXYhK4GNTgonvXh81oqfXwCSWAyDPiTYFDWVfWM9C4ApxMLyc0XvJte75Rla+bPC08oYN3OlhbbvP3twBL/w9SsfxvkbpFn2ZfGSTXZhyiq4vjmQHW1pnFvGelwgU4v3eeRE/MjoCnE7M/Q5thpuog6WGf7CbKERnWZn8QsUaJsZSEkg6Bv2jm69ye57ab5rrOUaeMlstTfdlaHAEkUgLX/NXq7RbGwv82hkHY5b2vYcXeh34tUMBL6os3OdRlooN9ZQGkVIISvxVZpSHkYC20DFNh1Bb0ovjfujlTcka81GnbUhFGZtRuoVQ1RVpMO8xtx3YKBLp4do3hPmnRCV5hCm43OIjYx9Ov2dqICV3AaNXSLV1dW39Bak/RBiIDGHzOIW2+VMPjvvypBjmPv/tmbqNHWPSAWOxTyMx6E1gFCZvi+5F+BgkdC3Lm7U0BU0NfvsXajZd8sXnIllvEMrikCLoI/yurvexNDcF1RW/FhMsoua0eerwczcNm66pGjHm05p9DR6lFeJZrtqeqZuojdxBWy4vH6ghyJaupergoX+nmdG3JYeRttCFF/ITI68TeCES5V3Y0C3psYAg1XxcGRLGd4chPo/4xwiLkijWtgt0/to5ljGBwfK7r62PHZfL1Dp+i7V3w7hmOlhbXzP+zhMZn1GCk7KY=";
        final String base64Key = "MIIFDjBABgkqhkiG9w0BBQ0wMzAbBgkqhkiG9w0BBQwwDgQIAgEAAoIBAQACAggAMBQGCCqGSIb3DQMHBAgwggS9AgEAMASCBMh4EHl7aNSCaMDA1VlRoXCZ5UUmqErAbucRBAKNQXH8t8gVCl/ItHMI2hMJ76QOECOqEi1Y89cDpegDvh/INXyMsXbzi87tfFzgq1O+9ID6aPWGg+bNGADXyXxDVdy7Nq/SCdoXvo66MTYwq8jyJeUHDHEGMVBcmZpD44VJCvLBxDcvByuevP4Wo2NKqJCwK+ecAdZc/8Rvd947SjbMHuS8BppfQWARVUqA5BLOkTAHNv6tEk/hncC7O2YOGSShart8fM8dokgGSyewHVFe08POuQ+WDHeVpvApH/SP29rwktSoiHRoL6dK+F2YeEB5SuFW9LQgYCutjapmUP/9TC3Byro9Li6UrvQHxNmgMFGQJSYjFdqlGjLibfuguLp7pueutbROoZaSxU8HqlfYxLkpJUxUwNI1ja/1t3wcivtWknVXBd13R06iVfU1HGe8Kb4u5il4a4yP4p7VT4RE3b1SBLJeG+BxHiE8gFaaKcX/Cl6JV14RPTvk/6VnAtEQ66qHJex21KKuiJo2JoOmDXVHmvGQlWXNjYgoPx28Xd5WsofL+n7HDR2Ku8XgwJw6IXBJGuoday9qWN9v/k7DGlNGB6Sm4gdVUmycMP6EGhB1vFTiDfOGQO42ywmcpKoMETPVQ5InYKE0xAOckgcminDgxWjtUHjBDPEKifEjYudPwKmR6Cf4ZdGvUWwY/zq9pPAC9bu423KeBCnSL8AQ4r5SVsW6XG0njamwfNjpegwh/YG7sS7sDtZ8gi7r6tZYjsOqZlCYU0j7QTBpuQn81Yof2nQRCFxhRJCeydmIA8+z0nXrcElk7NDPk4kYQS0VitJ2qeQYNENzGBglROkCl2y6GlxAG80IBtReCUp/xOSdlwDR0eim+SNkdStvmQM5IcWBuDKwGZc1A4v/UoLl7niV9fpl4X6bUX8lZzY4gidJOafoJ30VoY/lYGkrkEuz3GpbbT5v8fF3iXVRlEqhlpe8JSGu7Rd2cPcJSkQ1Cuj/QRhHPhFMF2KhTEf95c9ZBKI8H7SvBi7eLXfSW2Y0ve6vXBZKyjK9whgCU9iVOsJjqRXpAccaWOKi420CjmS0+uwj/Xr2wLZhPEjBA/G6Od30+eG9mICmbp/5wAGhK/ZxCT17ZETyFmOMo49jl9pxdKocJNuzMrLpSz7/g5Jwp8+y8Ck5YP7AX0R/dVA0t37DO7nAbQT5XVSYpMVh/yvpYJ9WR+tb8Yg1h2lERLR2fbuhQRcwmisZR2W3Sr2b7hX9MCMkMQw8y2fDJrzLrqKqkHcjvnI/TdzZW2MzeQDoBBb3fmgvjYg07l4kThS73wGX992w2Y+a1A2iirSmrYEm9dSh16JmXa8boGQAONQzQkHh7vpw0IBs9cnvqO1QLB1GtbBztUBXonA4TxMKLYZkVrrd2RhrYWMsDp7MpC4M0p/DA3E/qscYwq1OpwriewNdx6XXqMZbdUNqMP2viBY2VSGmNdHtVfbN/rnaeJetFGX7XgTVYD7wDq8TW9yseCK944jcT+y/o0YiT9j3OLQ2Ts0LDTQskpJSxRmXEQGy3NBDOYFTvRkcGJEQJItuol8NivJN1H9LoLIUAlAHBZxfHpUYx66YnP4PdTdMIWH+nxyekKPFfAT7olQ=";
        final String password = "12345678a";

//        /***Crear factura por valores. Vea: https://docs.fiscalapi.com/modes-of-operation ** */
//
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setTypeCode("I");
//        invoice.setSeries("F");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setPaymentFormCode("01");
//        invoice.setPaymentMethodCode("PUE");
//        invoice.setExpeditionZipCode("42501");
//
//        // Emisor
//        InvoiceIssuer emisor = new InvoiceIssuer();
//        emisor.setLegalName("KARLA FUENTE NOLASCO");
//        emisor.setTin("FUNK671228PH6");
//        emisor.setTaxRegimeCode("621");
//
//        // Certificados emisor (sellos)
//        List<TaxCredential> sellos = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0=Certificado (.cer) | 1 Clave privada (.key)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 0=Certificado (.cer) | 1 Clave privada (.key)
//        key.setPassword(password);
//
//
//        //asignar certificado y clave privada a la lista sellos
//        sellos.add(cer);
//        sellos.add(key);
//
//        // Asignar sellos del emisor al emisor.
//        emisor.setTaxCredentials(sellos);
//
//        //Asignar el emisor a la factura
//        invoice.setIssuer(emisor);
//
//
//        // Receptor
//        InvoiceRecipient receptor = new InvoiceRecipient();
//        receptor.setLegalName("ESCUELA KEMPER URGATE"); // Razón social
//        receptor.setTin("EKU9003173C9"); // RFC
//        receptor.setZipCode("42501");
//        receptor.setTaxRegimeCode("601");
//        receptor.setCfdiUseCode("G01");
//        receptor.setEmail("someone@somewhere.com");
//
//        invoice.setRecipient(receptor);
//
//        // Productos / Servicios de la factura.
//
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//
//        item.setItemCode("01010101");
//        item.setQuantity("9.5");
//        item.setUnitOfMeasurementCode("E48");
//        item.setDescription("Invoicing software as a service.");
//        item.setUnitPrice("3587.75");
//        item.setTaxObjectCode("02");
//        item.setItemSku("7506022301697");
//        item.setDiscount("255.85");
//
//        // impuestos del producto
//
//        List<ItemTax> taxes = new ArrayList<>();
//        ItemTax iva = new ItemTax();
//        iva.setTaxCode("002"); // iva
//        iva.setTaxTypeCode("Tasa"); // Tasa
//        iva.setTaxRate("0.160000"); // 16%
//        iva.setTaxFlagCode("T"); // T = Traslado | R = Retención
//
//        //Agrega iva a los impuestos
//        taxes.add(iva);
//
//        //Agrega la lista de impuestos al producto.
//        item.setItemTaxes(taxes);
//
//        // Agrega el producto a la lista de productos.
//        items.add(item);
//
//        // Agrega la lista de productos a la factura.
//        invoice.setItems(items);
//
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);


//        // Crear factura global por valores

//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setTypeCode("I");
//        invoice.setSeries("F");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setCurrencyCode("MXN");
//        invoice.setPaymentFormCode("01");
//        invoice.setPaymentMethodCode("PUE");
//        invoice.setExpeditionZipCode("01160");
//
//        // Información global
//        GlobalInformation globalInfo = new GlobalInformation();
//        globalInfo.setPeriodicityCode("01");
//        globalInfo.setMonthCode("05");
//        globalInfo.setYear(2025);
//        invoice.setGlobalInformation(globalInfo);
//
//        // Emisor
//        InvoiceIssuer emisor = new InvoiceIssuer();
//        emisor.setLegalName("KARLA FUENTE NOLASCO");
//        emisor.setTin("FUNK671228PH6");
//        emisor.setTaxRegimeCode("621");
//
//        // Certificados emisor (sellos)
//        List<TaxCredential> sellos = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0=Certificado (.cer) | 1 Clave privada (.key)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 0=Certificado (.cer) | 1 Clave privada (.key)
//        key.setPassword(password);
//
//        // asignar certificado y clave privada a la lista sellos
//        sellos.add(cer);
//        sellos.add(key);
//
//        // Asignar sellos del emisor al emisor.
//        emisor.setTaxCredentials(sellos);
//
//        // Asignar el emisor a la factura
//        invoice.setIssuer(emisor);
//
//        // Receptor (Público en general para factura global)
//        InvoiceRecipient receptor = new InvoiceRecipient();
//        receptor.setLegalName("PUBLICO EN GENERAL");
//        receptor.setTin("XAXX010101000");
//        receptor.setZipCode("01160");
//        receptor.setTaxRegimeCode("616");
//        receptor.setCfdiUseCode("S01");
//        receptor.setEmail("someone@somewhere.com");
//
//        invoice.setRecipient(receptor);
//
//        // Ventas al publico en general
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//
//        item.setItemCode("01010101");
//        item.setQuantity("1.0");
//        item.setUnitOfMeasurementCode("ACT");
//        item.setDescription("Venta");
//        item.setUnitPrice("1230.00");
//        item.setTaxObjectCode("02");
//        item.setItemSku("venta0001");
//        item.setDiscount("255.85");
//
//        // impuestos del producto
//        List<ItemTax> taxes = new ArrayList<>();
//        ItemTax iva = new ItemTax();
//        iva.setTaxCode("002"); // IVA
//        iva.setTaxTypeCode("Tasa"); // Tasa
//        iva.setTaxRate("0.160000"); // 16%
//        iva.setTaxFlagCode("T"); // T = Traslado | R = Retención
//
//        // Agrega iva a los impuestos
//        taxes.add(iva);
//
//        // Agrega la lista de impuestos al producto
//        item.setItemTaxes(taxes);
//
//        // Agrega el producto a la lista de productos
//        items.add(item);
//
//        // Agrega la lista de productos a la factura
//        invoice.setItems(items);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);



//        // Crear factura global por referencias

//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setTypeCode("I");
//        invoice.setSeries("F");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setCurrencyCode("MXN");
//        invoice.setPaymentFormCode("01");
//        invoice.setPaymentMethodCode("PUE");
//        invoice.setExpeditionZipCode("01160");
//
//        // Información global
//        GlobalInformation globalInfo = new GlobalInformation();
//        globalInfo.setPeriodicityCode("01");
//        globalInfo.setMonthCode("05");
//        globalInfo.setYear(2025);
//        invoice.setGlobalInformation(globalInfo);
//
//        // Emisor por referencia
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setId("78d380fd-1b69-4e3c-8bc0-4f57737f7d5f");
//        invoice.setIssuer(issuer);
//
//        // Receptor por referencia
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setId("4e7ba2d7-2302-42f1-9fe4-6b75069f0fc9");
//        invoice.setRecipient(recipient);
//
//        // Ventas al publico en general
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//
//        item.setItemCode("01010101");
//        item.setQuantity("1.0");
//        item.setUnitOfMeasurementCode("ACT");
//        item.setDescription("Venta");
//        item.setUnitPrice("1230.00");
//        item.setTaxObjectCode("02");
//        item.setItemSku("venta0001");
//        item.setDiscount("255.85");
//
//        // impuestos del producto
//        List<ItemTax> taxes = new ArrayList<>();
//        ItemTax iva = new ItemTax();
//        iva.setTaxCode("002"); // IVA
//        iva.setTaxTypeCode("Tasa"); // Tasa
//        iva.setTaxRate("0.160000"); // 16%
//        iva.setTaxFlagCode("T"); // T = Traslado | R = Retención
//
//        // Agrega iva a los impuestos
//        taxes.add(iva);
//
//        // Agrega la lista de impuestos al producto
//        item.setItemTaxes(taxes);
//
//        // Agrega el producto a la lista de productos
//        items.add(item);
//
//        // Agrega la lista de productos a la factura
//        invoice.setItems(items);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);




//        //*** Generar factura con IVA excento por valores.***//
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setTypeCode("I");
//        invoice.setSeries("F");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setPaymentFormCode("01");
//        invoice.setPaymentMethodCode("PUE");
//        invoice.setExpeditionZipCode("42501");
//
//        // Emisor
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setTin("FUNK671228PH6");
//        issuer.setLegalName("KARLA FUENTE NOLASCO");
//        issuer.setTaxRegimeCode("621");
//
//        // Certificados del emisor
//        List<TaxCredential> credentials = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0 = Certificado (.cer)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 1 = Clave privada (.key)
//        key.setPassword(password);
//
//        credentials.add(cer);
//        credentials.add(key);
//
//        issuer.setTaxCredentials(credentials);
//        invoice.setIssuer(issuer);
//
//        // Receptor
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setTin("EKU9003173C9");
//        recipient.setLegalName("ESCUELA KEMPER URGATE");
//        recipient.setZipCode("42501");
//        recipient.setTaxRegimeCode("601");
//        recipient.setCfdiUseCode("G01");
//        recipient.setEmail("someone@somewhere.com");
//        invoice.setRecipient(recipient);
//
//        // Productos / Servicios
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setItemCode("01010101");
//        item.setQuantity("9.5");
//        item.setUnitOfMeasurementCode("E48");
//        item.setDescription("Invoicing software as a service");
//        item.setUnitPrice("3587.75");
//        item.setTaxObjectCode("02");
//        item.setItemSku("7506022301697");
//        item.setDiscount("255.85");
//
//        // Impuestos del producto (IVA exento)
//        List<ItemTax> taxes = new ArrayList<>();
//        ItemTax tax = new ItemTax();
//        tax.setTaxCode("002");
//        tax.setTaxTypeCode("Exento");
//        tax.setTaxFlagCode("T"); // T = Traslado | R = Retención
//        taxes.add(tax);
//        item.setItemTaxes(taxes);
//
//        items.add(item);
//        invoice.setItems(items);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);


//        // Generar factura IVA tasa cero
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setTypeCode("I");
//        invoice.setSeries("F");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setPaymentFormCode("01");
//        invoice.setPaymentMethodCode("PUE");
//        invoice.setExpeditionZipCode("42501");
//
//        // Emisor
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setTin("FUNK671228PH6");
//        issuer.setLegalName("KARLA FUENTE NOLASCO");
//        issuer.setTaxRegimeCode("621");
//
//        // Certificados del emisor
//        List<TaxCredential> credentials = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0 = Certificado (.cer)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 1 = Clave privada (.key)
//        key.setPassword(password);
//
//        credentials.add(cer);
//        credentials.add(key);
//
//        issuer.setTaxCredentials(credentials);
//        invoice.setIssuer(issuer);
//
//        // Receptor
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setTin("EKU9003173C9");
//        recipient.setLegalName("ESCUELA KEMPER URGATE");
//        recipient.setZipCode("42501");
//        recipient.setTaxRegimeCode("601");
//        recipient.setCfdiUseCode("G01");
//        recipient.setEmail("someone@somewhere.com");
//        invoice.setRecipient(recipient);
//
//        // Productos / Servicios
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setItemCode("01010101");
//        item.setQuantity("9.5");
//        item.setUnitOfMeasurementCode("E48");
//        item.setDescription("Invoicing software as a service");
//        item.setUnitPrice("3587.75");
//        item.setTaxObjectCode("02");
//        item.setItemSku("7506022301697");
//        item.setDiscount("255.85");
//
//        // Impuestos del producto (IVA tasa cero)
//        List<ItemTax> taxes = new ArrayList<>();
//        ItemTax tax = new ItemTax();
//        tax.setTaxCode("002");
//        tax.setTaxTypeCode("Tasa");
//        tax.setTaxRate("0.000000");
//        tax.setTaxFlagCode("T"); // T = Traslado | R = Retención
//        taxes.add(tax);
//        item.setItemTaxes(taxes);
//
//        items.add(item);
//        invoice.setItems(items);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);



//        // Generar factura por referencias
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("F");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setPaymentFormCode("01");
//        invoice.setCurrencyCode("MXN");
//        invoice.setTypeCode("I");
//        invoice.setExpeditionZipCode("42501");
//        invoice.setPaymentMethodCode("PUE");
//
//        // Emisor por referencia
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
//        invoice.setIssuer(issuer);
//
//        // Receptor por referencia
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
//        invoice.setRecipient(recipient);
//
//        // Producto / Servicio por referencia
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setId("114a4be5-fb65-40b2-a762-ff0c55c6ebfa");
//        item.setQuantity("2.0");
//        item.setDiscount("255.85");
//        items.add(item);
//        invoice.setItems(items);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);


        // Generar factura con precios dinámicos
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("F");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setPaymentFormCode("01");
//        invoice.setCurrencyCode("MXN");
//        invoice.setTypeCode("I");
//        invoice.setExpeditionZipCode("42501");
//        invoice.setPaymentMethodCode("PUE");
//
//        // Emisor por referencia
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
//        invoice.setIssuer(issuer);
//
//        // Receptor por referencia
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
//        invoice.setRecipient(recipient);
//
//        // Producto / Servicio por referencia
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setId("114a4be5-fb65-40b2-a762-ff0c55c6ebfa");
//        item.setQuantity("1.0");
//        item.setUnitPrice("200.00");
//        items.add(item);
//        invoice.setItems(items);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);



//        // Generar nota de crédito por valores
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("CN");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setPaymentFormCode("03");
//        invoice.setCurrencyCode("MXN");
//        invoice.setTypeCode("E");
//        invoice.setExpeditionZipCode("01160");
//        invoice.setPaymentMethodCode("PUE");
//
//
//        // Emisor
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setTin("FUNK671228PH6");
//        issuer.setLegalName("KARLA FUENTE NOLASCO");
//        issuer.setTaxRegimeCode("621");
//
//        // Certificados del emisor
//        List<TaxCredential> credentials = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0 = Certificado (.cer)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 1 = Clave privada (.key)
//        key.setPassword(password);
//
//        credentials.add(cer);
//        credentials.add(key);
//
//        issuer.setTaxCredentials(credentials);
//        invoice.setIssuer(issuer);
//
//        // Receptor
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setTin("EKU9003173C9");
//        recipient.setLegalName("ESCUELA KEMPER URGATE");
//        recipient.setZipCode("42501");
//        recipient.setTaxRegimeCode("601");
//        recipient.setCfdiUseCode("G01");
//        recipient.setEmail("someone@somewhere.com");
//        invoice.setRecipient(recipient);
//
//        // Facturas relacionadas
//        List<RelatedInvoice> relatedInvoices = new ArrayList<>();
//        RelatedInvoice related = new RelatedInvoice();
//        related.setUuid("5FB2822E-396D-4725-8521-CDC4BDD20CCF");
//        related.setRelationshipTypeCode("01");
//        relatedInvoices.add(related);
//        invoice.setRelatedInvoices(relatedInvoices);
//
//        // Productos / Servicios
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setItemCode("01010101");
//        item.setQuantity("0.5");
//        item.setUnitOfMeasurementCode("E48");
//        item.setDescription("Invoicing software as a service");
//        item.setUnitPrice("3587.75");
//        item.setTaxObjectCode("02");
//        item.setItemSku("7506022301697");
//
//        // Impuestos del producto
//        List<ItemTax> taxes = new ArrayList<>();
//        ItemTax tax = new ItemTax();
//        tax.setTaxCode("002");
//        tax.setTaxTypeCode("Tasa");
//        tax.setTaxRate("0.160000");
//        tax.setTaxFlagCode("T"); // T = Traslado | R = Retención
//        taxes.add(tax);
//        item.setItemTaxes(taxes);
//
//        items.add(item);
//        invoice.setItems(items);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);


//        // Generar nota de credito por referencias
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("CN");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setPaymentFormCode("03");
//        invoice.setCurrencyCode("MXN");
//        invoice.setTypeCode("E");
//        invoice.setExpeditionZipCode("01160");
//        invoice.setPaymentMethodCode("PUE");
//
//        // Emisor por referencia
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
//        invoice.setIssuer(issuer);
//
//        // Receptor por referencia
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
//        invoice.setRecipient(recipient);
//
//        // Facturas relacionadas
//        List<RelatedInvoice> relatedInvoices = new ArrayList<>();
//        RelatedInvoice related = new RelatedInvoice();
//        related.setUuid("5FB2822E-396D-4725-8521-CDC4BDD20CCF");
//        related.setRelationshipTypeCode("01");
//        relatedInvoices.add(related);
//        invoice.setRelatedInvoices(relatedInvoices);
//
//        // Productos / Servicios por referencia
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setId("114a4be5-fb65-40b2-a762-ff0c55c6ebfa");
//        item.setQuantity("0.5");
//        items.add(item);
//        invoice.setItems(items);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);

        // Generar nota de crédito con precios dinámicos
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("CN");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setPaymentFormCode("03");
//        invoice.setCurrencyCode("MXN");
//        invoice.setTypeCode("E");
//        invoice.setExpeditionZipCode("01160");
//        invoice.setPaymentMethodCode("PUE");
//
//        // Emisor por referencia
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
//        invoice.setIssuer(issuer);
//
//        // Receptor por referencia
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
//        invoice.setRecipient(recipient);
//
//        // Facturas relacionadas
//        List<RelatedInvoice> relatedInvoices = new ArrayList<>();
//        RelatedInvoice related = new RelatedInvoice();
//        related.setUuid("5FB2822E-396D-4725-8521-CDC4BDD20CCF");
//        related.setRelationshipTypeCode("01");
//        relatedInvoices.add(related);
//        invoice.setRelatedInvoices(relatedInvoices);
//
//        // Productos / Servicios por referencia
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setId("114a4be5-fb65-40b2-a762-ff0c55c6ebfa");
//        item.setQuantity("0.5");
//        item.setUnitPrice("150.0");
//        items.add(item);
//        invoice.setItems(items);

//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);







//        // Genera complemento de pago por valores
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("CP");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setCurrencyCode("XXX");
//        invoice.setTypeCode("P");
//        invoice.setExpeditionZipCode("01160");
//
//        // Emisor
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setTin("FUNK671228PH6");
//        issuer.setLegalName("KARLA FUENTE NOLASCO");
//        issuer.setTaxRegimeCode("621");
//
//        // Certificados del emisor
//        List<TaxCredential> credentials = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0 = Certificado (.cer)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 1 = Clave privada (.key)
//        key.setPassword(password);
//
//        credentials.add(cer);
//        credentials.add(key);
//
//        issuer.setTaxCredentials(credentials);
//        invoice.setIssuer(issuer);
//
//        // Receptor
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setTin("EKU9003173C9");
//        recipient.setLegalName("ESCUELA KEMPER URGATE");
//        recipient.setZipCode("42501");
//        recipient.setTaxRegimeCode("601");
//        recipient.setCfdiUseCode("CP01");
//        recipient.setEmail("someone@somewhere.com");
//        invoice.setRecipient(recipient);
//
//        // Ítem (Complemento de pago, se utiliza un ítem para reflejar el pago)
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setItemCode("84111506");
//        item.setQuantity("1.0");
//        item.setUnitOfMeasurementCode("ACT");
//        item.setDescription("Pago");
//        item.setUnitPrice("0.0");
//        item.setTaxObjectCode("01");
//        items.add(item);
//        invoice.setItems(items);
//
//        // Pagos
//        List<InvoicePayment> payments = new ArrayList<>();
//        InvoicePayment payment = new InvoicePayment();
//        payment.setPaymentDate("2026-02-09T10:00:00");
//        payment.setPaymentFormCode("28");
//        payment.setCurrencyCode("MXN");
//        payment.setAmount("11600.00");
//        payment.setSourceBankTin("BSM970519DU8");
//        payment.setSourceBankAccount("1234567891012131");
//        payment.setTargetBankTin("BBA830831LJ2");
//        payment.setTargetBankAccount("1234567890");
//
//        // Facturas pagadas en este pago
//        List<PaidInvoice> paidInvoices = new ArrayList<>();
//        PaidInvoice paidInvoice = new PaidInvoice();
//        paidInvoice.setUuid("5C7B0622-01B4-4EB8-96D0-E0DEBD89FF0F");
//        paidInvoice.setSeries("F");
//        paidInvoice.setNumber("1501");
//        paidInvoice.setCurrencyCode("MXN");
//        paidInvoice.setPartialityNumber(1);
//        paidInvoice.setSubTotal("10000.0");
//        paidInvoice.setPreviousBalance("11600.00");
//        paidInvoice.setPaymentAmount("11600.00");
//        paidInvoice.setRemainingBalance("0.0");
//        paidInvoice.setTaxObjectCode("02");
//
//        // Impuestos de la factura pagada
//        List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();
//        PaidInvoiceTax paidTax = new PaidInvoiceTax();
//        paidTax.setTaxCode("002");
//        paidTax.setTaxTypeCode("Tasa");
//        paidTax.setTaxRate("0.160000");
//        paidTax.setTaxFlagCode("T"); // T = Traslado | R = Retención
//        paidInvoiceTaxes.add(paidTax);
//
//        paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
//        paidInvoices.add(paidInvoice);
//        payment.setPaidInvoices(paidInvoices);
//
//        payments.add(payment);
//        invoice.setPayments(payments);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);


//        // Generar complemento de pago por referencias
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("CP");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setCurrencyCode("XXX");
//        invoice.setTypeCode("P");
//        invoice.setExpeditionZipCode("01160");
//
//
//        // Emisor por referencia
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setId("3f3478b4-60fd-459e-8bfc-f8239fc96257");
//        invoice.setIssuer(issuer);
//
//        // Receptor por referencia
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setId("96b46762-d246-4a67-a562-510a25dbafa9");
//        invoice.setRecipient(recipient);
//
//        // Pagos
//        List<InvoicePayment> payments = new ArrayList<>();
//        InvoicePayment payment = new InvoicePayment();
//        payment.setPaymentDate("2024-06-03T14:44:56");
//        payment.setPaymentFormCode("28");
//        payment.setCurrencyCode("MXN");
//        payment.setAmount("11600.00");
//        payment.setSourceBankTin("BSM970519DU8");
//        payment.setSourceBankAccount("1234567891012131");
//        payment.setTargetBankTin("BBA830831LJ2");
//        payment.setTargetBankAccount("1234567890");
//
//        // Facturas pagadas en este pago
//        List<PaidInvoice> paidInvoices = new ArrayList<>();
//        PaidInvoice paidInvoice = new PaidInvoice();
//        paidInvoice.setUuid("5C7B0622-01B4-4EB8-96D0-E0DEBD89FF0F");
//        paidInvoice.setSeries("F");
//        paidInvoice.setNumber("1501");
//        paidInvoice.setCurrencyCode("MXN");
//        paidInvoice.setPartialityNumber(1);
//        paidInvoice.setSubTotal("10000.0");
//        paidInvoice.setPreviousBalance("11600.00");
//        paidInvoice.setPaymentAmount("11600.00");
//        paidInvoice.setRemainingBalance("0.0");
//        paidInvoice.setTaxObjectCode("02");
//
//        // Impuestos de la factura pagada
//        List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();
//        PaidInvoiceTax paidTax = new PaidInvoiceTax();
//        paidTax.setTaxCode("002");
//        paidTax.setTaxTypeCode("Tasa");
//        paidTax.setTaxRate("0.160000");
//        paidTax.setTaxFlagCode("T");
//        paidInvoiceTaxes.add(paidTax);
//
//        paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
//        paidInvoices.add(paidInvoice);
//        payment.setPaidInvoices(paidInvoices);
//
//        payments.add(payment);
//        invoice.setPayments(payments);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);


//        // Genera complemento de pago, factura en MXN y el pago en USD
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("usd-mxn");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setCurrencyCode("XXX");
//        invoice.setTypeCode("P");
//        invoice.setExpeditionZipCode("01160");
//
//        // Emisor
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setTin("FUNK671228PH6");
//        issuer.setLegalName("KARLA FUENTE NOLASCO");
//        issuer.setTaxRegimeCode("621");
//
//        // Certificados del emisor
//        List<TaxCredential> credentials = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0 = Certificado (.cer)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 1 = Clave privada (.key)
//        key.setPassword(password);
//
//        credentials.add(cer);
//        credentials.add(key);
//
//        issuer.setTaxCredentials(credentials);
//        invoice.setIssuer(issuer);
//
//        // Receptor
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setTin("EKU9003173C9");
//        recipient.setLegalName("ESCUELA KEMPER URGATE");
//        recipient.setZipCode("42501");
//        recipient.setTaxRegimeCode("601");
//        recipient.setCfdiUseCode("CP01");
//        recipient.setEmail("someone@somewhere.com");
//        invoice.setRecipient(recipient);
//
//        // Ítem (Complemento de pago)
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setItemCode("84111506");
//        item.setQuantity("1.0");
//        item.setUnitOfMeasurementCode("ACT");
//        item.setDescription("Pago");
//        item.setUnitPrice("0.0");
//        item.setTaxObjectCode("01");
//        items.add(item);
//        invoice.setItems(items);
//
//        // Pagos
//        List<InvoicePayment> payments = new ArrayList<>();
//        InvoicePayment payment = new InvoicePayment();
//        payment.setPaymentDate("2024-06-03T14:44:56");
//        payment.setPaymentFormCode("28");
//        payment.setCurrencyCode("USD");
//        payment.setExchangeRate("20.64");
//        payment.setAmount("5.62");
//        payment.setSourceBankTin("BSM970519DU8");
//        payment.setSourceBankAccount("1234567891012131");
//        payment.setTargetBankTin("BBA830831LJ2");
//        payment.setTargetBankAccount("1234567890");
//
//        // Facturas pagadas en este pago
//        List<PaidInvoice> paidInvoices = new ArrayList<>();
//        PaidInvoice paidInvoice = new PaidInvoice();
//        paidInvoice.setUuid("4a5d025b-813a-4acf-9f32-8fb61f4918ac");
//        paidInvoice.setSeries("F");
//        paidInvoice.setNumber("2");
//        paidInvoice.setCurrencyCode("MXN");
//        paidInvoice.setEquivalence("20.64");
//        paidInvoice.setPartialityNumber(1);
//        paidInvoice.setSubTotal("100.00");
//        paidInvoice.setPreviousBalance("116.00");
//        paidInvoice.setPaymentAmount("116.00");
//        paidInvoice.setRemainingBalance("0.0");
//        paidInvoice.setTaxObjectCode("02");
//
//        // Impuestos de la factura pagada
//        List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();
//
//        PaidInvoiceTax tax1 = new PaidInvoiceTax();
//        tax1.setTaxCode("002");
//        tax1.setTaxTypeCode("Tasa");
//        tax1.setTaxRate("0.160000");
//        tax1.setTaxFlagCode("T");
//        paidInvoiceTaxes.add(tax1);
//
//        PaidInvoiceTax tax2 = new PaidInvoiceTax();
//        tax2.setTaxCode("002");
//        tax2.setTaxTypeCode("Tasa");
//        tax2.setTaxRate("0.106667");
//        tax2.setTaxFlagCode("R");
//        paidInvoiceTaxes.add(tax2);
//
//        PaidInvoiceTax tax3 = new PaidInvoiceTax();
//        tax3.setTaxCode("001");
//        tax3.setTaxTypeCode("Tasa");
//        tax3.setTaxRate("0.100000");
//        tax3.setTaxFlagCode("R");
//        paidInvoiceTaxes.add(tax3);
//
//        paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
//        paidInvoices.add(paidInvoice);
//        payment.setPaidInvoices(paidInvoices);
//
//        payments.add(payment);
//        invoice.setPayments(payments);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);



//        // Genera complemento de pago, factura en USD y el pago en MXN
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("MXN-USD");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setCurrencyCode("XXX");
//        invoice.setTypeCode("P");
//        invoice.setExpeditionZipCode("01160");
//
//        // Emisor
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setTin("FUNK671228PH6");
//        issuer.setLegalName("KARLA FUENTE NOLASCO");
//        issuer.setTaxRegimeCode("621");
//
//        // Certificados del emisor
//        List<TaxCredential> credentials = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0 = Certificado (.cer)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 1 = Clave privada (.key)
//        key.setPassword(password);
//
//        credentials.add(cer);
//        credentials.add(key);
//
//        issuer.setTaxCredentials(credentials);
//        invoice.setIssuer(issuer);
//
//        // Receptor
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setTin("EKU9003173C9");
//        recipient.setLegalName("ESCUELA KEMPER URGATE");
//        recipient.setZipCode("42501");
//        recipient.setTaxRegimeCode("601");
//        recipient.setCfdiUseCode("CP01");
//        recipient.setEmail("someone@somewhere.com");
//        invoice.setRecipient(recipient);
//
//        // Ítem (Complemento de pago)
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setItemCode("84111506");
//        item.setQuantity("1.0");
//        item.setUnitOfMeasurementCode("ACT");
//        item.setDescription("Pago");
//        item.setUnitPrice("0.0");
//        item.setTaxObjectCode("01");
//        items.add(item);
//        invoice.setItems(items);
//
//        // Pagos
//        List<InvoicePayment> payments = new ArrayList<>();
//        InvoicePayment payment = new InvoicePayment();
//        payment.setPaymentDate("2024-06-03T14:44:56");
//        payment.setPaymentFormCode("28");
//        payment.setCurrencyCode("MXN");
//        payment.setAmount("921.23");
//        payment.setSourceBankTin("BSM970519DU8");
//        payment.setSourceBankAccount("1234567891012131");
//        payment.setTargetBankTin("BBA830831LJ2");
//        payment.setTargetBankAccount("1234567890");
//
//        // Facturas pagadas en este pago
//        List<PaidInvoice> paidInvoices = new ArrayList<>();
//        PaidInvoice paidInvoice = new PaidInvoice();
//        paidInvoice.setUuid("4a5d025b-813a-4acf-9f32-8fb61f4918ac");
//        paidInvoice.setSeries("F");
//        paidInvoice.setNumber("2");
//        paidInvoice.setCurrencyCode("USD");
//        paidInvoice.setEquivalence("0.045331");
//        paidInvoice.setPartialityNumber(1);
//        paidInvoice.setSubTotal("36.000");
//        paidInvoice.setPreviousBalance("41.76");
//        paidInvoice.setPaymentAmount("41.76");
//        paidInvoice.setRemainingBalance("0.0");
//        paidInvoice.setTaxObjectCode("02");
//
//        // Impuestos de la factura pagada
//        List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();
//
//        PaidInvoiceTax tax1 = new PaidInvoiceTax();
//        tax1.setTaxCode("002");
//        tax1.setTaxTypeCode("Tasa");
//        tax1.setTaxRate("0.160000");
//        tax1.setTaxFlagCode("T");
//        paidInvoiceTaxes.add(tax1);
//
//        PaidInvoiceTax tax2 = new PaidInvoiceTax();
//        tax2.setTaxCode("002");
//        tax2.setTaxTypeCode("Tasa");
//        tax2.setTaxRate("0.106667");
//        tax2.setTaxFlagCode("R");
//        paidInvoiceTaxes.add(tax2);
//
//        PaidInvoiceTax tax3 = new PaidInvoiceTax();
//        tax3.setTaxCode("001");
//        tax3.setTaxTypeCode("Tasa");
//        tax3.setTaxRate("0.100000");
//        tax3.setTaxFlagCode("R");
//        paidInvoiceTaxes.add(tax3);
//
//        paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
//        paidInvoices.add(paidInvoice);
//        payment.setPaidInvoices(paidInvoices);
//
//        payments.add(payment);
//        invoice.setPayments(payments);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);



        // Genera complemento de pago, factura en USD y el pago en EUR
//        Invoice invoice = new Invoice();
//        invoice.setVersionCode("4.0");
//        invoice.setSeries("MXN-USD");
//        invoice.setDate("2026-02-09T10:00:00");
//        invoice.setCurrencyCode("XXX");
//        invoice.setTypeCode("P");
//        invoice.setExpeditionZipCode("01160");
//
//
//        // Emisor
//        InvoiceIssuer issuer = new InvoiceIssuer();
//        issuer.setTin("FUNK671228PH6");
//        issuer.setLegalName("KARLA FUENTE NOLASCO");
//        issuer.setTaxRegimeCode("621");
//
//        // Certificados del emisor
//        List<TaxCredential> credentials = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0 = Certificado (.cer)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 1 = Clave privada (.key)
//        key.setPassword(password);
//
//        credentials.add(cer);
//        credentials.add(key);
//
//        issuer.setTaxCredentials(credentials);
//        invoice.setIssuer(issuer);
//
//        // Receptor
//        InvoiceRecipient recipient = new InvoiceRecipient();
//        recipient.setTin("EKU9003173C9");
//        recipient.setLegalName("ESCUELA KEMPER URGATE");
//        recipient.setZipCode("42501");
//        recipient.setTaxRegimeCode("601");
//        recipient.setCfdiUseCode("CP01");
//        recipient.setEmail("someone@somewhere.com");
//        invoice.setRecipient(recipient);
//
//        // Ítem (Complemento de pago)
//        List<InvoiceItem> items = new ArrayList<>();
//        InvoiceItem item = new InvoiceItem();
//        item.setItemCode("84111506");
//        item.setQuantity("1.0");
//        item.setUnitOfMeasurementCode("ACT");
//        item.setDescription("Pago");
//        item.setUnitPrice("0.0");
//        item.setTaxObjectCode("01");
//        items.add(item);
//        invoice.setItems(items);
//
//        // Pagos
//        List<InvoicePayment> payments = new ArrayList<>();
//        InvoicePayment payment = new InvoicePayment();
//        payment.setPaymentDate("2024-06-03T14:44:56");
//        payment.setPaymentFormCode("28");
//        payment.setCurrencyCode("EUR");
//        payment.setExchangeRate("25.00");
//        payment.setAmount("100.00");
//        payment.setSourceBankTin("BSM970519DU8");
//        payment.setSourceBankAccount("1234567891012131");
//        payment.setTargetBankTin("BBA830831LJ2");
//        payment.setTargetBankAccount("1234567890");
//
//        // Facturas pagadas en este pago
//        List<PaidInvoice> paidInvoices = new ArrayList<>();
//        PaidInvoice paidInvoice = new PaidInvoice();
//        paidInvoice.setUuid("4a5d025b-813a-4acf-9f32-8fb61f4918ac");
//        paidInvoice.setSeries("F");
//        paidInvoice.setNumber("2");
//        paidInvoice.setCurrencyCode("USD");
//        paidInvoice.setEquivalence("1.160");
//        paidInvoice.setPartialityNumber(1);
//        paidInvoice.setSubTotal("100.0");
//        paidInvoice.setPreviousBalance("116.00");
//        paidInvoice.setPaymentAmount("116.00");
//        paidInvoice.setRemainingBalance("0.0");
//        paidInvoice.setTaxObjectCode("02");
//
//        // Impuestos de la factura pagada
//        List<PaidInvoiceTax> paidInvoiceTaxes = new ArrayList<>();
//
//        PaidInvoiceTax tax1 = new PaidInvoiceTax();
//        tax1.setTaxCode("002");
//        tax1.setTaxTypeCode("Tasa");
//        tax1.setTaxRate("0.160000");
//        tax1.setTaxFlagCode("T");
//        paidInvoiceTaxes.add(tax1);
//
//        PaidInvoiceTax tax2 = new PaidInvoiceTax();
//        tax2.setTaxCode("002");
//        tax2.setTaxTypeCode("Tasa");
//        tax2.setTaxRate("0.106667");
//        tax2.setTaxFlagCode("R");
//        paidInvoiceTaxes.add(tax2);
//
//        PaidInvoiceTax tax3 = new PaidInvoiceTax();
//        tax3.setTaxCode("001");
//        tax3.setTaxTypeCode("Tasa");
//        tax3.setTaxRate("0.100000");
//        tax3.setTaxFlagCode("R");
//        paidInvoiceTaxes.add(tax3);
//
//        paidInvoice.setPaidInvoiceTaxes(paidInvoiceTaxes);
//        paidInvoices.add(paidInvoice);
//        payment.setPaidInvoices(paidInvoices);
//
//        payments.add(payment);
//        invoice.setPayments(payments);
//
//        ApiResponse<Invoice> apiResponse = client.getInvoiceService().create(invoice);
//        System.out.println(apiResponse);


//        // Cancelación de factura por valores. Vea https://docs.fiscalapi.com/catalogs-info#catalogo-de-motivos-de-cancelacion-de-cfdi
//        InvoiceCancellationRequest request = new InvoiceCancellationRequest();
//        request.setInvoiceUuid("ca0758bf-16f6-43c4-b317-8b51fa201d7c");
//        request.setTin("FUNK671228PH6");
//        request.setCancellationReasonCode("01");
//        request.setReplacementUuid("de841944-bd4f-4bb8-adfe-2a2282787c62");
//
//        List<TaxCredential> credentials = new ArrayList<>();
//
//        TaxCredential cer = new TaxCredential();
//        cer.setBase64File(base64Cer);
//        cer.setFileType(0); // 0 = Certificado (.cer)
//        cer.setPassword(password);
//
//        TaxCredential key = new TaxCredential();
//        key.setBase64File(base64Key);
//        key.setFileType(1); // 1 = Clave privada (.key)
//        key.setPassword(password);
//
//        credentials.add(cer);
//        credentials.add(key);
//
//        request.setTaxCredentials(credentials);
//
//        ApiResponse<InvoiceCancellationResponse> apiResponse = client.getInvoiceService().cancel(request);
//        System.out.println(apiResponse);


//        // Cancelación de facturas por valores. Vea https://docs.fiscalapi.com/catalogs-info#catalogo-de-motivos-de-cancelacion-de-cfdi
//        InvoiceCancellationRequest request = new InvoiceCancellationRequest();
//        request.setId("29abb222-5a15-4f6c-876e-cf27be104886");
//        request.setCancellationReasonCode("02");
//        //request.setReplacementUuid("de841944-bd4f-4bb8-adfe-2a2282787c62"); //Obligatorio cuando el motivo de cancelación es 01
//
//        ApiResponse<InvoiceCancellationResponse> apiResponse = client.getInvoiceService().cancel(request);
//        System.out.println(apiResponse);


//        // Consultar situación (status) de una factura por valores
//        InvoiceStatusRequest request = new InvoiceStatusRequest();
//        request.setIssuerTin("POPJ450924HD6");
//        request.setRecipientTin("MEJJ940824C61");
//        request.setInvoiceTotal("430.00");
//        request.setInvoiceUuid("8e0fdc23-e148-4cf5-b3ce-4459f31c9c45");
//        request.setLast8DigitsIssuerSignature("oxPKRg==");
//
//        ApiResponse<InvoiceStatusResponse> apiResponse = client.getInvoiceService().status(request);
//        System.out.println(apiResponse);



//        // Consultar situación (status) de una factura por referencias
//        InvoiceStatusRequest request = new InvoiceStatusRequest();
//        request.setId("b984ce17-05c0-431c-98de-7e28a378d909");
//
//        ApiResponse<InvoiceStatusResponse> apiResponse = client.getInvoiceService().status(request);
//        System.out.println(apiResponse);


//        // Genera PDF de una factura por valores
//        PdfRequest request = new PdfRequest();
//        request.setInvoiceId("96d93ff4-95c6-4381-858a-6551259d17ad");
//        request.setBandColor("#FFA500");
//        request.setFontColor("#FFFFFF");
//        request.setBase64Logo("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");
//
//        ApiResponse<PdfResponse> apiResponse = client.getInvoiceService().getPdf(request);
//        System.out.println(apiResponse);


//        // Genera PDF de una factura por referencias.
//        PdfRequest request = new PdfRequest();
//        request.setInvoiceId("96d93ff4-95c6-4381-858a-6551259d17ad");
//        ApiResponse<PdfResponse> apiResponse = client.getInvoiceService().getPdf(request);
//        System.out.println(apiResponse);



//        // Enviar factura al correo por valores
//        InvoiceEmailRequest request = new InvoiceEmailRequest();
//        request.setInvoiceId("96d93ff4-95c6-4381-858a-6551259d17ad");
//        request.setBandColor("#FFA500");
//        request.setFontColor("#FFFFFF");
//        request.setToEmail("email@domain.com");
//        request.setBase64Logo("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");
//
//        ApiResponse<Boolean> apiResponse = client.getInvoiceService().send(request);
//        System.out.println(apiResponse);


//        // Enviar factura al correo por referencias
//        InvoiceEmailRequest request = new InvoiceEmailRequest("96d93ff4-95c6-4381-858a-6551259d17ad", "soporte@fiscalapi.com");
//
//        ApiResponse<Boolean> apiResponse = client.getInvoiceService().send(request);
//        System.out.println(apiResponse);


//        // Recuperar XML de una factura por id.
//        ApiResponse<XmlResponse> response = client.getInvoiceService().getXml("b984ce17-05c0-431c-98de-7e28a378d909");
//        System.out.println(response);


        //endregion

        //region Catalogos de descarga masiva
        // Obtener todos los catálogos de descarga masiva disponibles
        // ApiResponse<List<String>> apiResponse = client.getDownloadCatalogService().getList();
        // System.out.println(apiResponse);


        // Listar los registros del catálogo 'SatInvoiceStatuses' de descarga masiva.
        // ApiResponse<List<CatalogDto>> apiResponse = client.getDownloadCatalogService().listCatalog("SatInvoiceStatuses");
        // System.out.println(apiResponse);
        //endregion

        //region Reglas y solicitudes de descarga masiva
        // Obtener lista paginada de reglas de descarga masiva
        // Send request (pageNumber=1, pageSize=2)
        // ApiResponse<PagedList<DownloadRule>> apiResponse = client.getDownloadRuleService().getList(1, 2);
        // System.out.println(apiResponse);


        // Obtener regla de descarga por ID
        // Send request
        // ApiResponse<DownloadRule> apiResponse = client.getDownloadRuleService().getById("3d5dd474-c025-4183-8ef8-b5a0d863b42c", false);
        // System.out.println(apiResponse);



        // Crear regla de descarga masiva
        // Regla para descargar CFDI recibidos y vigentes
        // DownloadRule request = new DownloadRule();
        // request.setPersonId("b0c1cf6c-153a-464e-99df-5741f45d6695"); // Persona que recibió los CFDI
        // request.setDescription("Regla descarga demo ...");
        // request.setSatQueryTypeId("CFDI");
        // request.setDownloadTypeId("Recibidos");
        //   request.setSatInvoiceStatusId("Vigente");

        // ApiResponse<DownloadRule> apiResponse = client.getDownloadRuleService().create(request);
        // System.out.println(apiResponse);



        // Crear regla de descarga de prueba
        // Send request
        // ApiResponse<DownloadRequest> apiResponse = client.getDownloadRuleService().createTestRule();
        // System.out.println(apiResponse);



        // Actualizar regla de descarga masiva
        // Actualizar descripción
        // DownloadRule request = new DownloadRule();
        // request.setId("");
        // request.setDescription("Regla descarga actualizada");

        // Send request
        // ApiResponse<DownloadRule> apiResponse = client.getDownloadRuleService().update(request);
        // System.out.println(apiResponse);


        // Eliminar regla de descarga masiva
        // Send request
        // ApiResponse<Boolean> apiResponse = client.getDownloadRuleService().delete("ac1ae13b-74e3-4774-90eb-3a050c9841d8");
        // System.out.println(apiResponse);

        //region Reglas de reporte
        // Listar reglas de reporte (sin paginar)
        // ApiResponse<List<ReportRule>> apiResponse = client.getReportRuleService().getList();
        // System.out.println(apiResponse);

        // Obtener regla de reporte por ID
        // ApiResponse<ReportRule> apiResponse = client.getReportRuleService().getById("38b64b6d-1066-4db6-a08e-1e268cbf49c1");
        // System.out.println(apiResponse);

        // Crear regla de reporte para un RFC emisor
        // ReportRule rule = new ReportRule();
        // rule.setTin("EKU9003173C9");
        // rule.setBase64Logo("<LOGO_PNG_O_JPEG_EN_BASE64>");
        // rule.setBandColor("#E01B84");
        // rule.setFontColor("#FFFFFF");
        // ApiResponse<String> apiResponse = client.getReportRuleService().create(rule);
        // System.out.println(apiResponse);

        // Actualizar regla de reporte (el id de la regla es el de la ruta)
        // ReportRule rule = new ReportRule();
        // rule.setTin("EKU9003173C9");
        // rule.setBase64Logo("<LOGO_PNG_O_JPEG_EN_BASE64>");
        // rule.setBandColor("#E01B84");
        // rule.setFontColor("#FFFFFF");
        // rule.setIncomeReportId("SYS-REPORT-0001");
        // rule.setCreditNoteReportId("SYS-REPORT-0002");
        // rule.setPaymentReportId("SYS-REPORT-0003");
        // rule.setPayrollReportId("SYS-REPORT-0004");
        // rule.setTransportationReportId("SYS-REPORT-0005");
        // ApiResponse<Boolean> apiResponse = client.getReportRuleService().update("38b64b6d-1066-4db6-a08e-1e268cbf49c1", rule);
        // System.out.println(apiResponse);

        // Eliminar regla de reporte
        // ApiResponse<Boolean> apiResponse = client.getReportRuleService().delete("38b64b6d-1066-4db6-a08e-1e268cbf49c1");
        // System.out.println(apiResponse);

        // Listar reportes disponibles para los campos *ReportId de una regla
        // ApiResponse<List<Report>> apiResponse = client.getReportService().getList();
        // System.out.println(apiResponse);
        //endregion

        // ---------------Solicitudes de descarga masiva -----------------------

        // Obtener lista paginada de solicitudes de descarga masiva
        // Send request (pageNumber=1, pageSize=2)
        // ApiResponse<PagedList<DownloadRequest>> apiResponse = client.getDownloadRequestService().getList(1, 2);
        // System.out.println(apiResponse);



        // Obtener solicitud de descarga por ID
        // ApiResponse<DownloadRequest> apiResponse = client.getDownloadRequestService().getById("1ac351f3-e411-43e9-92bd-e0516516ee2b", true);
        // System.out.println(apiResponse);



        // Listar XMLs por solicitud Id
        // Obtener lista paginada de Xmls descargados asociados a una solicitud de descarga
        // ApiResponse<PagedList<Xml>> apiResponse = client.getDownloadRequestService().getXmls("d97cc2bc-4d7a-43e4-9c6f-1771bcf1d239");
        // System.out.println(apiResponse);



        // Listar meta-items por solicitudId
        // Obtener lista paginada de metadatos descargados asociados a una solicitud de descarga
        // ApiResponse<PagedList<MetadataItem>> apiResponse = client.getDownloadRequestService().getMetadataItems("d97cc2bc-4d7a-43e4-9c6f-1771bcf1d239");
        // System.out.println(apiResponse);



        // Descargar paquete por solicitud ID
        // Descargar paquete (.zip file) de una solicitud de descarga masiva
        // ApiResponse<List<FileResponse>> apiResponse = client.getDownloadRequestService().downloadPackage("d97cc2bc-4d7a-43e4-9c6f-1771bcf1d239");
        // System.out.println(apiResponse);


        // Obtener SAT request por solicitud ID
        // Descargar SAT request (.xml file) de una solicitud de descarga masiva (debug/testing)
        // ApiResponse<FileResponse> apiResponse = client.getDownloadRequestService().downloadSatRequest("d97cc2bc-4d7a-43e4-9c6f-1771bcf1d239");
        // System.out.println(apiResponse);


        // Obtener SAT response por solicitud ID
        // Descargar SAT response (.xml file) de una solicitud de descarga masiva (debug/testing)
        // ApiResponse<FileResponse> apiResponse = client.getDownloadRequestService().downloadSatResponse("d97cc2bc-4d7a-43e4-9c6f-1771bcf1d239");
        // System.out.println(apiResponse);


        // Crear solicitud de descarga masiva
        // Crear solicitud para descargar facturas de los últimos 5 días
        // DownloadRequest request = new DownloadRequest();
        // request.setDownloadRuleId("a339a292-37fe-422e-a28a-f93e6025c72f");
        // request.setDownloadRequestTypeId("Manual");
        // request.setStartDate("2026-02-09T10:00:00");
        // request.setEndDate("2026-02-09T10:00:00");

        // ApiResponse<DownloadRequest> apiResponse = client.getDownloadRequestService().create(request);
        // System.out.println(apiResponse);


        // Eliminar solicitud de descarga masiva
        // ApiResponse<Boolean> apiResponse = client.getDownloadRequestService().delete("097e1674-09bc-433b-829b-19f9661420d3");
        // System.out.println(apiResponse);

        // Buscar solicitud de descarga masiva por fecha de creación
        // ApiResponse<List<DownloadRequest>> apiResponse = client.getDownloadRequestService().search("2026-02-09T10:00:00");
        // System.out.println(apiResponse);
        //endregion

//region timbres
//       Listar movimientos
//         ApiResponse<PagedList<StampTransaction>> apiResponse = client.getStampService().getList(1, 10);
//         System.out.println(apiResponse);

//      Obtener movimiento por ID
//                ApiResponse<StampTransaction> transactionResponse = client.getStampService().getById("77678d6d-94b1-4635-aa91-15cdd7423aab", false);
//                System.out.println(transactionResponse);        
//      Transferir timbres 
        //  StampTransactionParams transParams = new StampTransactionParams();
        //  transParams.setFromPersonId("1");
        //  transParams.setToPersonId("bef56254-0892-4558-95c3-f9c8729e4b0e");
        //  transParams.setAmount(1);
        //  transParams.setComments("venta de timbres");
        //  ApiResponse<Boolean> apiResponse = client.getStampService().transferStamps(transParams);
        //  System.out.println(apiResponse);

        //  //Retirar timbres
        //  StampTransactionParams transParams = new StampTransactionParams();
        //  transParams.setFromPersonId("bef56254-0892-4558-95c3-f9c8729e4b0e");
        //  transParams.setToPersonId("1");
        //  transParams.setAmount(1);
        //  transParams.setComments("prestamo");
        //  ApiResponse<Boolean> apiResponse = client.getStampService().withdrawStamps(transParams);
        //  System.out.println(apiResponse); 
//endregion
        System.out.printf("%s\n", "End Fiscalapi!");
    }
}