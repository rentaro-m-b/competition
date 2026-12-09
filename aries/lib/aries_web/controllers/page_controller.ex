defmodule AriesWeb.PageController do
  use AriesWeb, :controller

  def home(conn, _params) do
    render(conn, :home)
  end
end
