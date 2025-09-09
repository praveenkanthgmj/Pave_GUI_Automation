using Microsoft.OpenApi.Models;

        namespace SoapToRestDotNetService
        {
            public class Program
            {
                public static void Main(string[] args)
                {
                    var builder = WebApplication.CreateBuilder(args);

                    // Add Controllers with JSON camelCase
                    builder.Services.AddControllers()
                        .AddJsonOptions(options =>
                        {
                            options.JsonSerializerOptions.PropertyNamingPolicy = System.Text.Json.JsonNamingPolicy.CamelCase;
                        });

                    // Add Swagger (OpenAPI v3 spec)
                    builder.Services.AddEndpointsApiExplorer();
                    builder.Services.AddSwaggerGen(options =>
                    {
                        options.SwaggerDoc("v1", new OpenApiInfo
                        {
                            Title = "SoapToRest API",
                            Version = "v1",
                            Description = "An API to convert SOAP services to RESTful endpoints."
                        });
                    });

                    // CORS for frontend testing
                    builder.Services.AddCors(options =>
                    {
                        options.AddDefaultPolicy(policy =>
                        {
                            policy.AllowAnyOrigin()
                                .AllowAnyHeader()
                                .AllowAnyMethod();
                        });
                    });

                    var app = builder.Build();
                    app.UseSwagger();
                    app.UseSwaggerUI(options =>
                    {
                        options.SwaggerEndpoint("/swagger/v1/swagger.json", "SoapToRest API V1");
                        options.RoutePrefix = string.Empty; // Optional: make Swagger UI the homepage
                    });
                    

                    app.UseCors();
                    app.UseAuthorization();
                    app.MapControllers();
                    app.Run();
                }
            }
        }