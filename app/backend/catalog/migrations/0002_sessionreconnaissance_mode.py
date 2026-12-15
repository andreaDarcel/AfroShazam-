from django.db import migrations, models


class Migration(migrations.Migration):

    dependencies = [
        ("catalog", "0001_initial"),
    ]

    operations = [
        migrations.AddField(
            model_name="sessionreconnaissance",
            name="mode",
            field=models.CharField(
                choices=[("original", "Audio original"), ("humming", "Fredonner (Bêta)")],
                default="original",
                max_length=20,
            ),
        ),
    ]
