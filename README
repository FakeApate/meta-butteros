# ButterOS

Yocto/OpenEmbedded layer for the ButterOS distro targeting the Seeed reTerminal CM4 (machine `reterminal`).

## Dependencies

URI: https://codeberg.org/flk/meta-wayland.git
branch: scarthgap

url: https://github.com/agherzan/meta-raspberrypi.git
branch: scarthgap

## Adding the layer

From your build directory:

```
bitbake-layers add-layer meta-butteros
```

## Building with kas

- Install kas: https://kas.readthedocs.io/en/latest/
- Build the ButterOS image with the provided project file:

```bash
mkdir layers
git clone https://github.com/FakeApate/meta-butteros.git layers/meta-butteros
kas build layers/meta-butteros/kas/butteros.yml
```

## Containerized build

If you have trouble installing the dependencies, then build using the crops/poky image (links: https://hub.docker.com/r/crops/poky, https://github.com/crops/poky-container).

Example devcontainer.json:

```json
{
  "name": "yocto",
  "image": "crops/poky:fedora-40",
  "mounts": [
    "source=${localWorkspaceFolder}/work,target=/workdir,type=bind,consistency=cached"
  ],
  "workspaceFolder": "/workdir",
  "postCreateCommand": "pip3 install --user kas",
  "customizations": {
    "vscode": {
      "extensions": ["yocto-project.yocto-bitbake", "redhat.vscode-yaml"],
      "settings": {
        "bitbake.pathToBuildFolder": "${workspaceFolder}/build",
        "bitbake.pathToEnvScript": "${workspaceFolder}/layers/openembedded-core/oe-init-build-env",
        "bitbake.pathToBitbakeFolder": "${workspaceFolder}/layers/bitbake"
      }
    }
  }
}
```
