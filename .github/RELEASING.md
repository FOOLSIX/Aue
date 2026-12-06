# 发布到 CurseForge

发布目标：Another Unbreakable Enchantment，CurseForge 项目 ID 为 `1205604`，NeoForge。构建使用 `minecraft_version` / `neo_version` 指定的依赖及 Java 21；发布兼容版本读取 `gradle.properties` 中的 `support_version`，用英文逗号分隔：

```properties
support_version=1.21.1,26.1.2
```

CI 不会逐个运行列表中的版本。只修改 `support_version` 会触发版本检查，但 `mod_version` 未变时不会重新发布，也不会更改已经上传的文件；需要手动补发或在 CurseForge 中修改已有文件的兼容版本。

首次设置：在 [CurseForge 作者后台](https://authors.curseforge.com/)创建 API Token，保存到仓库 **Settings → Secrets and variables → Actions → New repository secret**，名称为 `CURSEFORGE_TOKEN`。

每次发布：修改 `gradle.properties` 的 `mod_version`，同步更新 `changelog.md` 顶部的版本号和更新内容，然后提交并推送到 `main`。工作流检测到版本变化后会自动构建并上传，发布类型为 `release`，等待工作流成功及 CurseForge 审核通过即可。

未修改 `gradle.properties` 时不触发工作流；版本号未变时只检查版本，不构建、不发布。无需创建标签或 GitHub Release。

流水线会校验版本和更新日志、运行 datagen、检查生成资源、构建并校验 JAR，再保存构建产物和当前版本的更新日志。datagen 的 `.cache` 文件不参与生成资源校验，也不打包进 JAR。

手动试运行或补发：进入 **Actions → Build and Publish to CurseForge → Run workflow**，填写要构建的 `ref`（分支、标签或提交），选择发布类型；勾选 `publish` 才会上传，否则仅构建校验。手动运行跳过版本变化判断，补发前确认该版本尚未上传。
