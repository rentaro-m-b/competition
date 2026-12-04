defmodule Competition.Plug do
  use Plug.Router
  alias Competition.Controllers

  plug :match
  plug Plug.Parsers,
       parsers: [:json],
       pass:  ["application/json"],
       json_decoder: Jason
  plug :dispatch

  get "v1/ping" do
    Controllers.Ping.handle()
    |> send_response(conn)
  end

  defp send_response(response, conn) do
    conn
    |> put_resp_content_type(response.content_type)
    |> send_resp(response.status_code, response.body)
  end
end
