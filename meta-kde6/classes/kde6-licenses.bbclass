do_populate_lic:prepend() {
    import os
    import re

    srcdir = d.getVar('S')
    licenses_dir = os.path.join(srcdir, 'LICENSES')

    # Unfortunately license text may differ in whitespace and empty lines. Some even seem to be wrong why I made this class in the 1st palce
    checksum_map = {
        'GPL-2.0-only': [
            '93e64b4a83c7e441e48bbdeeea05c977',
            '9e2385fe012386d34dcc5c9863070881',
            '3d26203303a722dedc6bf909d95ba815',
            '5430828348d2cf7d4b5e8395f774a68e'
        ],
        'GPL-2.0-or-later': [
            'fed54355545ffd980b814dab4a3b312c',
            '9e2385fe012386d34dcc5c9863070881',
            '93e64b4a83c7e441e48bbdeeea05c977',
            '3d26203303a722dedc6bf909d95ba815',
            '261bea1168c0bdfa73232ee90df11eb6',
            'e5dd98b12aa0d5fc4df0b870eb280be4'
        ],
        'GPL-3.0-only': [
            '1c76c4cc354acaac30ed4d5eefea7245',
            '49fc03046e56a282c0c743b5d3a55b7c',
            '8da5784ab1c72e63ac74971f88658166',
            '75d892af193fd5a298f724c4377d8f62'
        ],
        'GPL-3.0-or-later': [
            '1c76c4cc354acaac30ed4d5eefea7245',
            'f27defe1e96c2e1ecd4e0c9be8967949',
            '988c7bb1b3fa734a42451474efb25e9c',
            '8da5784ab1c72e63ac74971f88658166',
            '75d892af193fd5a298f724c4377d8f62', # nothing to see here lol plasma-workspace has double the same file
            '1ebbd3e34237af26da5dc08a4e440464',
            '227872fec356db6fdcc02dcdc4b8fb02',
            '49fc03046e56a282c0c743b5d3a55b7c' #tokodon6 mismatch
        ],
        'LGPL-2.0-only': [
            '6d2d9952d88b50a51a5c73dc431d06c7',
            '41890f71f740302b785c27661123bff5',
            'da48810c4ddf8e49efa031294a26b98c',
            'e3e049b303846e4de3eeafccf035a404'
        ],
        'LGPL-2.0-or-later': [
            '6d2d9952d88b50a51a5c73dc431d06c7',
            '65d3616852dbf7b1a6d4b53b00626032',
            'e3e049b303846e4de3eeafccf035a404',
            'da48810c4ddf8e49efa031294a26b98c',
            '1b4901975eb5f31328677c542e774452',
            'f84bf0be7e692fb13c86c88da0c7d472'
        ],
        'LGPL-2.1-only': [
            'fabba2a3bfeb22a6483d44e9ae824d3f',
            '41890f71f740302b785c27661123bff5',
            '147a320ed8b16b036829a0c71d424153',
            '310c7c93cf5181c6b0cc8229a1f3c6f6'
        ],
        'LGPL-2.1-or-later': [
            '2a4f4fd2128ea2f65047ee63fbca9f68',
            '41890f71f740302b785c27661123bff5',
            '147a320ed8b16b036829a0c71d424153',
            'c96ca6c1de8adc025adfada81d06fba5',
            '310c7c93cf5181c6b0cc8229a1f3c6f6'
        ],
        'LGPL-3.0-only': [
            'c51d3eef3be114124d11349ca0d7e117',
            '852ecadc0ac7e6f4d7144d5544a3815b',
            '8d51f5b5fd447f7a1040c3dc9f0a8de6',
            '1a523aee720780ffc0705c5bf17a6421',
            '7b8fde44990707e743d3613054065137'
        ],
        'LGPL-3.0-or-later': [
            'c51d3eef3be114124d11349ca0d7e117',
            '852ecadc0ac7e6f4d7144d5544a3815b',
            '3000208d539ec061b899bce1d9ce9404',
            'e6a600fd5e1d9cbde2d983680233ad02',
            '75d892af193fd5a298f724c4377d8f62',
            '7b8fde44990707e743d3613054065137',
            '8d51f5b5fd447f7a1040c3dc9f0a8de6'
        ],
        'AGPL-3.0-or-later' : [
            '216109e2c1c3eaf57de2bfc18c11c9f8'
        ],
        'GFDL-1.2-or-later': [
            '9f58808219e9a42ff1228309d6f83dc6',
            '9a4c4207e152ff95aa8539e9c1ed53e9'
        ],
        'GFDL-1.2-only': [
            'dece5982479574a535b4ca1565404032'
        ],
        'BSD-2-Clause': [
            '63d6ee386b8aaba70b1bf15a79ca50f2',
            'd0f280d1058e77e66264a9b9e10e6c89',
            '534956ece1a160a65f088a8f82672ef9',
            '4e290b17e3e05732730de37b44abef90',
            '000c37ead9822c219d89c4971eeb5163',
            'b22a8a46d6a5b4683e5ead0113f9be1d',
            'fea109fca5476fba8749c2d7adcf65eb'
        ],
        'BSD-3-Clause': [
            '954f4d71a37096249f837652a7f586c0',
            '71f739ef75581cae312e8c711bcdab16',
            'f225922a2c12dfa5218fb70c49db3ea6'
        ],
        'MIT': [
            '38aa75cf4c4c87f018227d5ec9638d75',
            '7dda4e90ded66ab88b86f76169f28663',
            '3912d958d00bac4a6b550f75d7c806bb',
            '4dd71a82d66fd9e3ca0cc65b8be370c0',
            'e267b5203c8a34cf7f21e5a2102df564',
            '57d76440fc5c9183c79d1747d18d2410'
        ],
        'MIT-CMU': [
            '91b70218e0db8e063ed88cd532cb801d',
            'b6936b5be2ab721140d9bf57c37b0b92'
        ],
        'LicenseRef-KDE-Accepted-LGPL': [
            '6a2eced623a7c9d0c8996ce24917d006',
            'e4b79a181b6483b37d39a27f4d75e60a',
            '691a624af766359d522c733953aac33a'
        ],
        'LicenseRef-KDE-Accepted-GPL': [
            'b8a14d4a3321110bced049d26f38c352',
            'b4c280013bbbadfbe92219498dc5228c',
            'b032779c022a8e3fd98ed708f74ee94f'
        ],
        'Unicode-DFS-2016': [
            '3daac258519ec32945c80ae0f7ba88f4',
            'daf288399a5d03ddccd02a70c48cfbce'
        ],
        'CC0-1.0': [
            '6fd064768b8d61c31ddd0540570fbd33',
            '65d3616852dbf7b1a6d4b53b00626032',
            '3853e2a78a247145b4aa16667736f6de',
            '7f7884b11fed7aa844f9af18466d8d89',
            '42abc30fb51173c80f7fea31f8a40ace'
        ],
        'CC-BY-3.0': [
            'af446a33861613646c64c376428c205b'
        ],
        'CC-BY-SA-4.0': [
            '9eb9fa51640fba9c2dbeb93fe711ae80',
            '7130783469368ceb248a4f03e89ea4b8',
            'b296faaab9c17d5874fd17967df54736',
            '4b39cb11ffa11c92d3f7a3431390e0d9'
        ],
        'CC-BY-4.0' : [
            '28bacf04b75cbad10cb7871e0b063188',
            '9b33bbd06fb58995fb0e299cd38d1838'
        ],
        'FSFAP': [
            '8955fcab4edf9b3c4d07aacf3141167b',
            '232368338ef6dc99de71c2e05ff12176',
            '3f77d7dded0a10af8a41fd3e42763cc8'
        ],
        'Artistic-2.0': [
            '7f086b1df814d268c59965d8db41f13c'
        ],
        'Font-exception-2.0': [
            '72e27d57aae0772d8c5171d2c9a43887',
            '2a541fe528663c0d49a11f17b0fd1733'
        ],
        'ISC' : [
            'ef10668efffb424cf750a7e712f84227',
            '1108ca4f15e2e55accf0f66de647cfd6'
        ],
        'Apache-2.0' : [
            'c846ebb396f8b174b10ded4771514fcc',
            '0f9cda00f501b4995fb04b5a5d896060'
        ],
        'LicenseRef-Qt-Commercial-exception-1.0' : [
            'd9d0aeb114751f2eea6f9e841228004a'
        ],
        'ODbL-1.0' : [
            'a10de9edd7a9fdaf675c51ed5ed1ab48',
            '3f52b15a33709232a08eae2558d7ad91'
        ],
        'EUPL-1.2' :[
            '41fa1e32337666d37d19786aebbf3923'
        ],
        'X11' : [
            '87f08485cf6ba3c63a00eda8ecba7f1d'
        ],
        'BSL-1.0' : [
            '4c66a2bad475d1a8f152667a4d0ada34'
        ]
    }

    # Generate a flat list of license identifiers from SPDX expressions.
    # Support legacy BitBake operators (& and |) as well.
    package_license_statement = d.getVar('LICENSE') or ''
    package_license_statement = re.sub(r'[()&|]', ' ', package_license_statement)

    license_operators = {'AND', 'OR', 'WITH'}

    recipe_licenses = list(dict.fromkeys(
        license_id for license_id in package_license_statement.split()
        if license_id.upper() not in license_operators
    ))

    # REUSE license QA whitelist.
    package_license_qa_whitelist = d.getVar('REUSE_LICENSECHECK_WHITELIST') or ''
    recipe_licenses_qa_whitelist = set(package_license_qa_whitelist.split())
    recipe_licenses_qa_whitelist.add('CC0-1.0')

    # Do not override explicit recipe license checksums.
    lic_files_chksum = d.getVar('LIC_FILES_CHKSUM') or ''

    if lic_files_chksum.strip():
        bb.note("Skip LIC_FILES_CHKSUM computation, value already set to: %s" % lic_files_chksum)
    else:
        if not os.path.isdir(licenses_dir):
            bb.fatal("REUSE license directory not found: %s" % licenses_dir)

        checksum_entries = []
        missing_licenses = []

        for license_id in recipe_licenses:
            license_file_path = os.path.join(licenses_dir, license_id + '.txt')

            # Not every alternative in an SPDX OR expression must have
            # a corresponding license file in the source archive.
            if not os.path.isfile(license_file_path):
                missing_licenses.append(license_id)
                continue

            # Reject unknown license identifiers instead of raising KeyError.
            if license_id not in checksum_map:
                bb.fatal(
                    "QA Issue: %s has no accepted checksums in kde6-licenses [reuse_license]" %
                    license_id
                )

            md5chksum = bb.utils.md5_file(license_file_path)

            if md5chksum not in checksum_map[license_id]:
                bb.fatal(
                    "QA Issue: %s has an unrecognized checksum: %s [reuse_license]" %
                    (license_id, md5chksum)
                )

            entry = "file://LICENSES/%s.txt;md5=%s" % (license_id, md5chksum)
            checksum_entries.append(entry)

        if not checksum_entries:
            bb.fatal(
                "Unable to generate LIC_FILES_CHKSUM for %s: no recognized license files found. "
                "LICENSE=%s; missing=%s" %
                (d.getVar('PN'), d.getVar('LICENSE'), ', '.join(missing_licenses))
            )

        d.setVar('LIC_FILES_CHKSUM', ' '.join(checksum_entries))
        bb.note("Set LIC_FILES_CHKSUM from known SPDX files to: %s" % d.getVar('LIC_FILES_CHKSUM'))

    # QA test for complete REUSE license statement.
    if d.getVar('KF6_REUSE_LICENSECHECK_ENABLED') == '1':
        if not os.path.isdir(licenses_dir):
            bb.warn(
                "QA Issue: LICENSES directory not found: %s [reuse_license]" %
                licenses_dir
            )
        else:
            recipe_license_set = set(recipe_licenses)

            for license_file in sorted(os.listdir(licenses_dir)):
                if not license_file.endswith('.txt'):
                    continue

                license_name = license_file[:-4]

                if license_name in recipe_license_set:
                    continue

                if license_name in recipe_licenses_qa_whitelist:
                    continue

                bb.warn(
                    "QA Issue: %s found in SRC but not in package license statement [reuse_license]" %
                    license_name
                )
}
