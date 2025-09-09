using Xunit;
        using Microsoft.AspNetCore.Mvc.Testing;
        using System.Net.Http;
        using System.Text;
        using System.Text.Json;
        using System.Threading.Tasks;
        using System.Collections.Generic;
        using SoapToRestDotNetService.Generated;
        namespace SoapToRestDotNetService.Tests
        {
            public class ControllerTests : IClassFixture<WebApplicationFactory<Program>>
            {
                private readonly HttpClient _client;

                public ControllerTests(WebApplicationFactory<Program> factory)
                {
                    _client = factory.CreateClient();
                }

                public static IEnumerable<object[]> GetTestCases()
                {
        
                    yield return new object[] {"PHSUsNapSoapService", "activate", new ActivateReq() };
                
                    yield return new object[] {"PHSUsNapSoapService", "reconcileCustomer", new ReconcileCustomerReq() };
                
                    yield return new object[] {"PHSUsNapSoapService", "getCustomer", new GetCustomerReq() };
                
                    yield return new object[] {"PHSUsNapSoapService", "getCustomerForMeiedn", new GetCustomerForMeiednReq() };
                
                    yield return new object[] {"PHSUsNapSoapService", "deleteCustomer", new DeleteCustomerReq() };
                
                    yield return new object[] {"PHSUsNapSoapService", "addMultipleSOCtoCustomer", new AddMultipleSOCtoCustomerReq() };
                
                    yield return new object[] {"PHSUsNapSoapService", "deleteMultipleSOCfromCustomer", new DeleteMultipleSOCfromCustomerReq() };
                
                    yield return new object[] {"PHSUsNapSoapService", "addSOCtoCustomer", new AddSOCtoCustomerReq() };
                
                }

                [Theory]
                [MemberData(nameof(GetTestCases))]
                public async Task TestServiceOperation_ReturnsOk(string serviceName, string operationName, object request)
                {
                    var jsonContent = new StringContent(JsonSerializer.Serialize(request), Encoding.UTF8, "application/json");
                    var response = await _client.PostAsync($"/api/{serviceName}/{operationName}", jsonContent);
                    response.EnsureSuccessStatusCode();
                }
            }
        }