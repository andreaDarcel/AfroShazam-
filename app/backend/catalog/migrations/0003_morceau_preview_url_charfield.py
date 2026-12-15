from django.db import migrations, models


class Migration(migrations.Migration):

    dependencies = [
        ("catalog", "0002_sessionreconnaissance_mode"),
    ]

    operations = [
        migrations.AlterField(
            model_name="morceau",
            name="preview_url",
            field=models.CharField(blank=True, default="", max_length=600),
        ),
    ]
