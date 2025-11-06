package com.familygrandi.karaoke.data.drive

import com.familygrandi.karaoke.model.SongList
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

data class DriveListResponse(val files: List<DriveFile>)
data class DriveFile(val id: String, val name: String, val mimeType: String)

interface DriveApi {
  // Opção A: baixar um index.json público
  @GET
  suspend fun fetchIndex(@Url publicJsonUrl: String): Response<SongList>

  // Opção B: listar arquivos de uma pasta pública com API key
  @GET("drive/v3/files")
  suspend fun listFiles(
    @Query("q") query: String,
    @Query("fields") fields: String = "files(id,name,mimeType)",
    @Query("key") apiKey: String
  ): DriveListResponse
}
