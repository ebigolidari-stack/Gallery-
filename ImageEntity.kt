​@Entity(tableName = "images")
data class ImageEntity(
@PrimaryKey val id: Long,
val path: String,
val latitude: Double?,
val longitude: Double?,
val embedding: FloatArray
)