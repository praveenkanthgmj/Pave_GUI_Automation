using Microsoft.AspNetCore.Mvc;
using RestToRestDotNetService.Models;

namespace RestToRestDotNetService.Controllers
{
    [ApiController]
    [Route("api/[controller]")]
    public class ApiController : ControllerBase
    {
        [HttpPost("user/adduser")]
        public ActionResult<ResponseModel> HandleaddUser([FromBody] RequestModel request)
        {
            // TODO: Implement logic for addUser
            return Ok(new ResponseModel { Message = "Handled POST /user/adduser" });
        }
        [HttpGet("user/getuser")]
        public ActionResult<ResponseModel> HandleGetUser()
        {
            // TODO: Implement logic for GetUser
            return Ok(new ResponseModel { Message = "Handled GET /user/getuser" });
        }
    }
}