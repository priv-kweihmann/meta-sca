## SPDX-License-Identifier: BSD-2-Clause
## Copyright (c) 2023, Konrad Weihmann

# This disables creating expensive SBOMs
# which just consume space and don't serve
# any purpose for our test distro

deltask do_collect_spdx_deps
deltask do_create_deploy_sbom
deltask do_create_image_sbom
deltask do_create_image_sbom_spdx
deltask do_create_image_spdx
deltask do_create_package_spdx
deltask do_create_recipe_sbom
deltask do_create_recipe_spdx
deltask do_create_rootfs_spdx
deltask do_create_spdx
deltask do_create_spdx_runtime
deltask create_deploy_spdx

SPDX_DEPLOY_TASKS:remove = "do_image_complete:create_image_spdx"
SPDX_DEPLOY_TASKS:remove = "do_deploy"

do_collect_spdx_deps[noexec] = True
do_create_deploy_sbom[noexec] = True
do_create_image_sbom[noexec] = True
do_create_image_sbom_spdx[noexec] = True
do_create_image_spdx[noexec] = True
do_create_package_spdx[noexec] = True
do_create_recipe_sbom[noexec] = True
do_create_recipe_spdx[noexec] = True
do_create_rootfs_spdx[noexec] = True
do_create_spdx[noexec] = True
do_create_spdx_runtime[noexec] = True
do_create_spdx_setscene[noexec] = True
create_deploy_spdx[noexec] = True

ROOTFS_POSTUNINSTALL_COMMAND:remove = "image_combine_spdx"
