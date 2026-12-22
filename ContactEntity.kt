@Entity(tableName = "contacts")
data class ContactEntity(
@PrimaryKey val id: Long,
val name: String
)